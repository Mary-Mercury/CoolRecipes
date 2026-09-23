package com.example.coolrecipes.data

import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {
    @GET("recipes?limit=0")
    suspend fun getAllRecipes(): Recipes

    @GET("recipes/{id}")
    suspend fun getRecipeById(@Path("id") id: Int): Recipe
}