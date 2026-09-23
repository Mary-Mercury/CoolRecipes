package com.example.coolrecipes.ui.screens.viewmodels

import android.util.Log
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.coolrecipes.data.ApiResult
import com.example.coolrecipes.data.Recipe
import com.example.coolrecipes.data.Recipes
import com.example.coolrecipes.data.RecipesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor (
    private val recipesRepository: RecipesRepository
): ViewModel() {

    private val _allRecipes = MutableStateFlow<ApiResult<Recipes>>(ApiResult.Loading)
    val allRecipes: StateFlow<ApiResult<Recipes>> = _allRecipes

    private val _recipes = MutableStateFlow<ApiResult<Recipes>>(ApiResult.Loading)
    val recipes: StateFlow<ApiResult<Recipes>> = _recipes

    private val _categories = mutableStateOf<List<String>>(listOf("All"))
    val categories: MutableState<List<String>> = _categories

    private val _selectedCategory = mutableStateOf("All")
    val selectedCategory: MutableState<String> = _selectedCategory

    init {
        viewModelScope.launch {
            _allRecipes.value = ApiResult.Loading
            try {
                val response = recipesRepository.getAllRecipes()
                _allRecipes.value = ApiResult.Success(response)
                val cuisines = response.recipes.map { it.cuisine }.distinct().sorted()
                _categories.value = listOf("All") + cuisines
                applyFilters()
            } catch (e: Exception) {
                _allRecipes.value = ApiResult.Error(e.message)
            }
            Log.d("RECIPES_VALUES", _allRecipes.value.toString())
        }
    }

    fun onCategorySelected(category: String) {
        _selectedCategory.value = category
        applyFilters()
    }

    private fun applyFilters() {
        val category = _selectedCategory.value
        val current = _allRecipes.value

        _recipes.value = if (category == "All") {
            current
        } else {
            when(current) {
                is ApiResult.Success -> {
                    val filteredRecipes = current.data.recipes.filter { recipe ->
                        recipe.cuisine == category
                    }
                    ApiResult.Success(Recipes(filteredRecipes.toMutableList()))
                }
                else -> {
                    current
                }
            }
        }
    }
}