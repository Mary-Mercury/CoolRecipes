package com.example.coolrecipes.ui.screens.elements

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecipeTopBar(
    title: String,
    onBackClick: () -> Unit,
    icon: ImageVector
) {
    TopAppBar(
        title = {
            Text(
                text = title,
                fontWeight = FontWeight.Bold
            )
        },
        navigationIcon = {

            IconButton(
                onClick = onBackClick
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = "Back"
                )
            }
        },
    )
}