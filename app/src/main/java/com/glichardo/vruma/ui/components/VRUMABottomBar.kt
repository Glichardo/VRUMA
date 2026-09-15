package com.glichardo.vruma.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun VRUMABottomBar(
    currentRoute: String,
    onNavigate: (String) -> Unit
) {
    val items = listOf(
        BottomBarItem(
            route = "home",
            label = "HOME"
        ),
        BottomBarItem(
            route = "vehicles",
            label = "VEHICLES"
        ),
        BottomBarItem(
            route = "maintenance",
            label = "SERVICE"
        ),
        BottomBarItem(
            route = "settings",
            label = "SETTINGS"
        )
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Black)
            .navigationBarsPadding()
            .padding(
                horizontal = 12.dp,
                vertical = 8.dp
            ),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        items.forEach { item ->

            val selected = currentRoute == item.route

            Column(
                modifier = Modifier
                    .weight(1f)
                    .clickable {
                        onNavigate(item.route)
                    }
                    .padding(vertical = 8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = if (selected) "●" else "○",
                    color = if (selected) {
                        Color.White
                    } else {
                        Color(0xFF666666)
                    },
                    style = MaterialTheme.typography.bodyMedium
                )

                Text(
                    text = item.label,
                    color = if (selected) {
                        Color.White
                    } else {
                        Color(0xFF666666)
                    },
                    style = MaterialTheme.typography.labelMedium
                )
            }
        }
    }
}

private data class BottomBarItem(
    val route: String,
    val label: String
)