package com.example.mycoffeeapp.screen.detailscreen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview
@Composable
fun DetailScreenBottomAppBar(){
    BottomAppBar(
        containerColor = Color.Transparent
    ){
        Row(
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            Column() {
                Text(text="Price",
                    fontSize = 16.sp)

                Spacer(modifier = Modifier.height(8.dp))

                Text(text="$4.53",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.SemiBold
                    )
            }


        }
    }
}