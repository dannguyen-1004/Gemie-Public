package com.example.gemie.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Large detail card for the profile currently selected on the leaderboard.
 * Shows the avatar, rank and points alongside the profile's achievement badges
 * and recently visited gems.
 */
@Composable
fun GemieProfileCard(
    rank: Int,
    name: String,
    points: Int,
    badges: List<String>,
    recentGems: List<String>,
    modifier: Modifier = Modifier,
    imageRes: Int? = null,
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().height(72.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {

            }

            Text(text = name, fontWeight = Bold, fontSize = 20.sp)
            if (badges.isEmpty()) {
                Text(text = "No badges yet", color = Color.Gray, fontSize = 12.sp)
            } else {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    badges.forEach { badge -> GemiePill(text = badge) }
                }
            }

            Text(text = "Recently Visited Gems", fontWeight = Bold)
            if (recentGems.isEmpty()) {
                Text(text = "No recent visits", color = Color.Gray, fontSize = 12.sp)
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    recentGems.forEach { gem ->
                        Text(text = "• $gem")
                    }
                }
            }
        }
    }
}



@Preview
@Composable
fun GemieProfileCardPreview() {
    GemieProfileCard(
        rank = 1,
        name = "Ruby",
        points = 980,
        badges = listOf("Explorer", "Top Collector", "Streak x7"),
        recentGems = listOf("Snell Library", "Centennial Common", "ISEC Atrium")
    )
}
