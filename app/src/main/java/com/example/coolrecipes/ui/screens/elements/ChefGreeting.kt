package com.example.coolrecipes.ui.screens.elements

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ChefGreeting(
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(10.dp)
        ) {
            Text(
                modifier = Modifier.padding(bottom = 5.dp),
                text = "Greetings, Chief!",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp
            )
            Text(
                text = "What would you prefer to cook today?"
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable()
fun ShowGreeting() {
    ChefGreeting(
        modifier = Modifier.fillMaxWidth()
    )
}
