package com.example.mycoffeeapp.screen.ui_components


import androidx.compose.foundation.layout.height
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.mycoffeeapp.R
import com.example.mycoffeeapp.ui.theme.LightBrown


@Preview
@Composable
fun Navbar() {

    val navItems = listOf(
        NavItem(title = "Home", icon = R.drawable.regular_outline_home),
        NavItem(title = "Cart", icon = R.drawable.regular_outline_bag),
        NavItem(title = "Favourites", icon = R.drawable.regular_outline_heart),
        NavItem(title = "Profile", icon = R.drawable.outline_account_circle_24),

        )

    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surfaceContainer,
        modifier = Modifier.height(100.dp)

    ) {
        navItems.forEachIndexed { index, item ->
            NavigationBarItem(
                icon={
                    Icon(
                        painter = painterResource(item.icon),
                        contentDescription = item.title
                    )
                },
                label={ Text(text=item.title) },
                modifier = Modifier.height(30.dp),
                onClick = {},
                selected = true,
                alwaysShowLabel = false,
                colors= NavigationBarItemDefaults.colors(
                    selectedIconColor = LightBrown,
                    selectedTextColor = LightBrown,
                    unselectedIconColor = Color.DarkGray,
                    unselectedTextColor = Color.DarkGray,
                    indicatorColor = LightBrown.copy(alpha = 0.01f)

                )


            )
        }
    }
}

data class NavItem(
    val title: String,
    val icon: Int
)