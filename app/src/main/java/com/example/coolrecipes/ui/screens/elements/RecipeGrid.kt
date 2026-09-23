package com.example.coolrecipes.ui.screens.elements

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.coolrecipes.data.Recipe

@Composable
fun RecipeGrid(
    onClick: () -> Unit,
    recipes: List<Recipe>,
    modifier: Modifier = Modifier
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = modifier
    ) {
        items(
            items = recipes, key = { it.id }
        ) { recipe ->
            RecipeCard (
                recipe = recipe,
                onClick = onClick
            )
        }
    }
}