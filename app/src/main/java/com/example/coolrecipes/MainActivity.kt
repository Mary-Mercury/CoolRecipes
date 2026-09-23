package com.example.coolrecipes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.coolrecipes.data.ApiResult
import com.example.coolrecipes.data.Recipes
import com.example.coolrecipes.ui.screens.AppNavigation
import com.example.coolrecipes.ui.screens.MainScreen
import com.example.coolrecipes.ui.screens.RecipeDetailScreen
import com.example.coolrecipes.ui.screens.elements.RecipeGrid
import com.example.coolrecipes.ui.screens.viewmodels.MainViewModel
import com.example.coolrecipes.ui.theme.CoolRecipesTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CoolRecipesTheme {
                AppNavigation()
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CoolRecipesTheme {
        Greeting("Android")
    }
}