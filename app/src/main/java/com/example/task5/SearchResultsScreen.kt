package com.example.task5

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@Composable
fun SearchResultsScreen(navController: NavHostController, category: String) {

    val recipes = when (category) {
        "🍳 Breakfast" -> listOf("🥞 Pancakes", "🥚 Omelette", "🥣 Oatmeal", "🥪 Avocado Toast", "🧇 Waffles")
        "🍛 Lunch" -> listOf("🥗 Caesar Salad", "🥪 Club Sandwich", "🍜 Ramen", "🌮 Tacos", "🌯 Burrito")
        "🍽️ Dinner" -> listOf("🥩 Steak", "🍝 Lasagna", "🍗 Roast Chicken", "🍣 Sushi", "🥘 Paella")
        "🍰 Dessert" -> listOf("🍦 Ice Cream", "🥧 Apple Pie", "🧁 Cupcakes", "🍫 Brownies", "🍮 Pudding")
        "🥤 Drinks" -> listOf("☕ Coffee", "🍵 Green Tea", "🥤 Smoothie", "🍋 Lemonade", "🥛 Milkshake")
        else -> listOf("🍕 Pizza", "🍝 Pasta", "🍔 Burger", "🍛 Biryani", "🍜 Noodles")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        
        IconButton(onClick = { navController.popBackStack() }) {
            Text("← Back", fontWeight = FontWeight.Bold)
        }

        Text(
            text = "Results for $category",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(recipes) { recipe ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                        .clickable {
                            navController.navigate("details/$recipe")
                        }
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = recipe,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Tap to view recipe details")
                    }
                }
            }
        }
    }
}
