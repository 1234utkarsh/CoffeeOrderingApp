package com.example.mycoffeeapp.screen.welcomescreen


import androidx.compose.ui.graphics.Color

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.mycoffeeapp.R
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun WelcomeScreen(){
    Box(
        modifier = Modifier.fillMaxSize()
            .background(color=Color.Black)
    ){
        Image(painter = painterResource(R.drawable.image_splash),
            contentDescription = "Coffee Image")

        Column(
            modifier = Modifier.fillMaxSize().padding(vertical = 60.dp, horizontal = 24.dp),
            verticalArrangement = Arrangement.Bottom,
            horizontalAlignment = Alignment.CenterHorizontally

        ) {
            Text(text="Fall in Love with Coffee in Blissful Delight!",
                color=Color.White,
                fontSize = 28.sp,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Bold)

            Spacer(modifier = Modifier.height(20.dp))

            Text(text="Welcome to our cozy coffee corner, where every cup is a delight for you",
                color=Color.LightGray,
                fontSize = 16.sp,
                textAlign = TextAlign.Center
                )

            Spacer(modifier = Modifier.height(40.dp))

            Button(
                onClick = {},
                modifier = Modifier.fillMaxWidth().height(50.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFC47B4D)
                ),
                shape = RoundedCornerShape(12.dp),


            ) {
                Text(text="Get Started",
                     fontSize = 20.sp,
                    textAlign = TextAlign.Center

                    )
            }

        }
    }
}
