package com.example.coolrecipes.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.coolrecipes.data.ApiResult
import com.example.coolrecipes.data.Recipes
import com.example.coolrecipes.ui.screens.elements.CategoriesLazyRow
import com.example.coolrecipes.ui.screens.elements.ChefGreeting
import com.example.coolrecipes.ui.screens.elements.LoadingIndicator
import com.example.coolrecipes.ui.screens.elements.RecipeCard
import com.example.coolrecipes.ui.screens.elements.RecipeGrid
import com.example.coolrecipes.ui.screens.viewmodels.MainViewModel

@Composable
fun MainScreen(
    navController: NavController,
    viewModel: MainViewModel = hiltViewModel()
) {
    val recipes by viewModel.recipes.collectAsState()
    val categories by viewModel.categories

    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) {
        when (recipes) {
            is ApiResult.Error -> {}
            is ApiResult.Loading -> {
                LoadingIndicator()
            }
            is ApiResult.Success -> {
                val products = (recipes as ApiResult.Success<Recipes>).data.recipes
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(it)
                        .padding(horizontal = 5.dp)
                ) {
                    ChefGreeting(
                        modifier = Modifier.padding(vertical = 15.dp)
                    )
                    CategoriesLazyRow(
                        categories = categories,
                        onSelected =  viewModel::onCategorySelected,
                        selected = viewModel.selectedCategory.value
                    )
//                    RecipeGrid(
//                        modifier = Modifier.fillMaxSize(),
//                        recipes = products,
//                        onClick = {
//                            navController.navigate(
//                                "detail${it.id}"
//                            )
//                        }
//                    )
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        modifier = Modifier.fillMaxSize()
                    ) {
                        items(
                            items = products, key = { it.id }
                        ) { recipe ->
                            RecipeCard (
                                recipe = recipe,
                                onClick = {
                                    navController.navigate("detail${recipe.id}")
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}