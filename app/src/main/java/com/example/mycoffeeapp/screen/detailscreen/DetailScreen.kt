package com.example.mycoffeeapp.screen.detailscreen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.mycoffeeapp.R
import com.example.mycoffeeapp.model.Product

@Preview(showBackground = true)
@Composable
fun DetailScreen(){
    val products = listOf(
        Product(1, "Espresso", "Strong and rich", 3.80, R.drawable.coffee_1),
        Product(2, "Latte", "Smooth and creamy", 4.20, R.drawable.coffee_2),
        Product(3, "Cappuccino", "Foamy and bold", 4.50, R.drawable.coffee_3),
        Product(4, "Americano", "Smooth diluted espresso", 3.50, R.drawable.coffee_4),
        Product(5, "Macchiato", "Espresso with a dash of milk foam", 4.00, R.drawable.coffee_5),
        Product(6, "Mocha", "Rich chocolatey coffee", 4.75, R.drawable.coffee_6)
    )

    Scaffold(
        topBar = {DetailScreenTopAppBar()},
        bottomBar = {DetailScreenBottomAppBar()}
    ) {
            innerPadding ->

        Column(
            modifier = Modifier.padding(innerPadding)
        ) {
            // Your screen content here
        }
    }
}