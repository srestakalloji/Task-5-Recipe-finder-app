package com.example.task5

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@Composable
fun HomeScreen(navController: NavHostController) {

    var searchText by remember { mutableStateOf("") }

    val categories = listOf(
        "🍳 Breakfast",
        "🍛 Lunch",
        "🍽️ Dinner",
        "🍰 Dessert",
        "🥤 Drinks"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Recipe Finder",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Hello! What would you like to cook today?",
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = searchText,
            onValueChange = { searchText = it },
            label = { Text("Search Recipes") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                val destination = if (searchText.isNotBlank()) "search/$searchText" else "search/All"
                navController.navigate(destination)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Search")
        }
        
        Button(
            onClick = {
                navController.navigate("favorites")
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Favorites")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Recipe Categories",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn {
            items(categories) { category ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                        .clickable {
                            navController.navigate("search/$category")
                        }
                ) {
                    Text(
                        text = category,
                        fontSize = 18.sp,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        }
    }
}
