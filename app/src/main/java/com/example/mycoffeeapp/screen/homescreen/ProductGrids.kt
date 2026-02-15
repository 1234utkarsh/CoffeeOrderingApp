package com.example.mycoffeeapp.screen.homescreen

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mycoffeeapp.model.Product

@Composable
fun ProductGrids(
    products:List<Product>
){
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(8.dp)
    ) {
        items(products.chunked(2)){
            rowItem->

            Row {

                rowItem.forEach { product ->

                    ProductCard(
                        product = product,
                        modifier = Modifier.weight(1f)
                    )
                }
            }


        }
    }
}


