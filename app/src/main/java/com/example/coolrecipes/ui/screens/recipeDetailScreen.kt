package com.example.coolrecipes.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.coolrecipes.R
import com.example.coolrecipes.data.ApiResult
import com.example.coolrecipes.ui.screens.elements.LoadingIndicator
import com.example.coolrecipes.ui.screens.elements.RecipeTopBar
import com.example.coolrecipes.ui.screens.viewmodels.RecipeDetailViewModel

@Composable
fun RecipeDetailScreen(
    navController: NavController,
    recipeId: Int,
    viewModel: RecipeDetailViewModel = hiltViewModel()
) {

    val product by viewModel.recipeDetail.collectAsState()

    LaunchedEffect(recipeId) {
        viewModel.fetchRecipeDetail(recipeId)
    }

    Scaffold(
        topBar = {
            RecipeTopBar(
                title = "Recipe details",
                onBackClick = { navController.popBackStack() },
                icon = ImageVector.vectorResource(R.drawable.arrow_back)
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when(val result = product) {
                is ApiResult.Error -> {

                }
                ApiResult.Loading -> {
                    LoadingIndicator()
                }
                is ApiResult.Success -> {
                    RecipeDetailContent(
                        details = result.data
                    )
                }
            }
        }
    }
}