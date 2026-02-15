package com.example.mycoffeeapp.screen.homescreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mycoffeeapp.R
import com.example.mycoffeeapp.model.Product
import com.example.mycoffeeapp.screen.ui_components.Navbar

@Preview(showBackground = true)
@Composable
fun HomeScreen() {
    val location = "Muzaffarpur, Bihar"
    Scaffold(
        bottomBar = { Navbar() }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(1f / 3f)

                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(
                            Color(0xFF303030),
                            Color(0xFF1F1F1F),
                            Color(0xFF121212)
                        )
                    )
                )

        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .padding(innerPadding)
        ) {
            Text(
                text = "location",
                color = Color.Gray,
                fontSize = 16.sp
            )

            Spacer(modifier = Modifier.height(4.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = location,
                    color = Color.White,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp
                )
                Icon(
                    imageVector = Icons.Default.KeyboardArrowDown,
                    contentDescription = "Change Location",
                    tint = Color.White
                )
            }
            Spacer(modifier = Modifier.height(40.dp))
            SearchBar()

            Spacer(modifier = Modifier.height(40.dp))

            Image(
                painter = painterResource(R.drawable.banner_1),
                contentDescription = "Banner"
            )

            Spacer(modifier = Modifier.height(20.dp))

            HomeScreenCategories()

            // create dummy data
            val products = listOf(
                Product(1, "Espresso", "Strong and rich", 3.80, R.drawable.coffee_1),
                Product(2, "Latte", "Smooth and creamy", 4.20, R.drawable.coffee_2),
                Product(3, "Cappuccino", "Foamy and bold", 4.50, R.drawable.coffee_3),
                Product(4, "Americano", "Smooth diluted espresso", 3.50, R.drawable.coffee_4),
                Product(5, "Macchiato", "Espresso with a dash of milk foam", 4.00, R.drawable.coffee_5),
                Product(6, "Mocha", "Rich chocolatey coffee", 4.75, R.drawable.coffee_6)
            )
            ProductGrids(products=products)
        }


    }
}

