package com.example.gemie.ui.screens


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gemie.ui.components.GemieBottomBar
import com.example.gemie.ui.components.GemieLeaderboardBar
import com.example.gemie.ui.components.GemieProfileCard
import com.example.gemie.ui.components.GemieProfilePreview

private data class LeaderboardEntry(
    val name: String,
    val points: Int,
    val badges: List<String>,
    val recentGems: List<String>,
)

private val leaderboardEntries = listOf(
    LeaderboardEntry(
        "Ruby", 980,
        badges = listOf("Explorer", "Top Collector", "Streak x7"),
        recentGems = listOf("Snell Library", "Centennial Common", "ISEC Atrium")
    ),
    LeaderboardEntry(
        "Sapphire", 910,
        badges = listOf("Trailblazer", "Streak x5"),
        recentGems = listOf("Marino Center", "Curry Student Center")
    ),
    LeaderboardEntry(
        "Emerald", 870,
        badges = listOf("Night Owl"),
        recentGems = listOf("Richards Hall", "Shillman Hall")
    ),
    LeaderboardEntry(
        "Topaz", 820,
        badges = listOf("Early Bird", "Streak x3"),
        recentGems = listOf("Ryder Hall", "Dodge Hall", "West Village")
    ),
    LeaderboardEntry(
        "Opal", 760,
        badges = emptyList(),
        recentGems = listOf("Behrakis Center")
    ),
)

/**
 * who: authenticated users
 * what: displays rankings and points earned by users
 * when: user navigates to the Leaderboard tab
 */
@Composable
fun Screen5Leaderboard(
    onNavigateToMap: () -> Unit = {},
    onNavigateToProfile: () -> Unit = {}
) {
    var selectedIndex by remember { mutableIntStateOf(0) }
    val selected = leaderboardEntries[selectedIndex]

    Scaffold(
        topBar = { GemieLeaderboardBar(isGlobalSelected = true) },
        bottomBar = { GemieBottomBar(
            isLeaderboard = true,
            onNavigateToMap = onNavigateToMap,
            onNavigateToProfile = onNavigateToProfile
        ) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = "Top Five",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                modifier = Modifier.padding(start = 16.dp, top = 8.dp)
            )

            // Top five, each a full-width selectable card
            leaderboardEntries.forEachIndexed { index, entry ->
                GemieProfilePreview(
                    rank = index + 1,
                    name = entry.name,
                    points = entry.points,
                    selected = index == selectedIndex,
                    onClick = { selectedIndex = index }
                )
            }

            // Larger detail card for the selected profile
            GemieProfileCard(
                rank = selectedIndex + 1,
                name = selected.name,
                points = selected.points,
                badges = selected.badges,
                recentGems = selected.recentGems
            )
        }
    }
}

@Preview
@Composable
fun Screen5LeaderboardPreview() {
    Screen5Leaderboard()
}
