package com.example.coolrecipes.ui.screens.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.coolrecipes.data.ApiResult
import com.example.coolrecipes.data.Recipe
import com.example.coolrecipes.data.RecipesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class RecipeDetailViewModel @Inject constructor(
    private val recipesRepository: RecipesRepository
): ViewModel() {

    private val _recipeDetail = MutableStateFlow<ApiResult<Recipe>>(ApiResult.Loading)
    val recipeDetail: StateFlow<ApiResult<Recipe>> = _recipeDetail

    fun fetchRecipeDetail(recipeId: Int) {
        _recipeDetail.value = ApiResult.Loading
        viewModelScope.launch {
            try {
                val response = recipesRepository.getRecipeById(recipeId)
                _recipeDetail.value = ApiResult.Success(response)
            } catch (e: Exception) {
                _recipeDetail.value = ApiResult.Error(e.message)
            }
        }
    }

}