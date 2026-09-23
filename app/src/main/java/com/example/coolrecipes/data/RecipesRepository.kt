package com.example.coolrecipes.data

import javax.inject.Inject

class RecipesRepository @Inject constructor(private val apiService: ApiService) {

    suspend fun getAllRecipes(): Recipes {
        return apiService.getAllRecipes()
    }

    suspend fun getRecipeById(id: Int): Recipe {
        return apiService.getRecipeById(id)
    }
}