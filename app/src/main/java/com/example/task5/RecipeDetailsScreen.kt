package com.example.task5

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@Composable
fun RecipeDetailsScreen(navController: NavHostController, recipeName: String) {

    var isFavorite by remember { mutableStateOf(false) }

    // Sample data logic to show different details for different food types
    val (ingredients, preparation) = when {
        recipeName.contains("Biryani") -> Pair(
            "• 2 Cups Basmati Rice\n• 500g Chicken\n• Biryani Masala\n• Yogurt",
            "1. Marinate chicken.\n2. Boil rice.\n3. Layer and cook on low flame."
        )
        recipeName.contains("Pizza") -> Pair(
            "• Pizza Dough\n• Tomato Sauce\n• Mozzarella Cheese\n• Toppings",
            "1. Roll out dough.\n2. Add sauce and cheese.\n3. Bake at 220°C for 15 mins."
        )
        recipeName.contains("Ice Cream") -> Pair(
            "• Heavy Cream\n• Condensed Milk\n• Vanilla Extract",
            "1. Whip the cream.\n2. Fold in condensed milk.\n3. Freeze for 6 hours."
        )
        recipeName.contains("Coffee") -> Pair(
            "• Coffee Beans\n• Water\n• Milk (optional)",
            "1. Grind beans.\n2. Brew with hot water.\n3. Add milk and enjoy."
        )
        recipeName.contains("Pancakes") -> Pair(
            "• Flour\n• Milk\n• Eggs\n• Maple Syrup",
            "1. Mix ingredients.\n2. Pour on hot griddle.\n3. Flip when bubbly."
        )
        else -> Pair(
            "• Main Ingredient\n• Spices\n• Water",
            "1. Prepare ingredients.\n2. Cook according to instructions.\n3. Serve hot."
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {

        Text(
            text = recipeName,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "🖼️ Image for $recipeName",
                modifier = Modifier.padding(50.dp),
                fontSize = 18.sp
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "🥕 Ingredients",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = ingredients,
            fontSize = 17.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "👨‍🍳 Preparation",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = preparation,
            fontSize = 17.sp
        )

        Spacer(modifier = Modifier.height(25.dp))

        Button(
            onClick = {
                navController.navigate("home")
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back to Home")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                isFavorite = !isFavorite
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            if (isFavorite)
                Text("❤️ Added to Favorites")
            else
                Text("🤍 Add to Favorites")
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}
