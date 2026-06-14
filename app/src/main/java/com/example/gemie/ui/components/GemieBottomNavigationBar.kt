package com.example.gemie.ui.components

import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun GemieBottomNavigationBar(
    selectedTab: String,
    onMapClick: () -> Unit = {},
    onLeaderboardClick: () -> Unit = {},
    onProfileClick: () -> Unit = {}
) {
    NavigationBar {
        NavigationBarItem(
            selected = selectedTab == "Map",
            onClick = onMapClick,
            icon = { Text("□") },
            label = { Text("Map") }
        )

        NavigationBarItem(
            selected = selectedTab == "Leaderboard",
            onClick = onLeaderboardClick,
            icon = { Text("□") },
            label = { Text("Leaderboard") }
        )

        NavigationBarItem(
            selected = selectedTab == "Profile",
            onClick = onProfileClick,
            icon = { Text("□") },
            label = { Text("Profile") }
        )
    }
}