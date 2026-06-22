package com.example.gemie.ui.screens

import com.example.gemie.ui.viewmodels.ProfileState
import com.example.gemie.models.User

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gemie.ui.components.GemieBadgeChip
import com.example.gemie.ui.components.GemieBottomBar
import com.example.gemie.ui.components.GemieButton
import com.example.gemie.ui.components.GemieCircularImage
import com.example.gemie.ui.components.GemieGemListItem
import com.example.gemie.ui.components.GemieStatCard
import com.example.gemie.ui.theme.GemieTheme

data class ProfileStat(
    val title: String,
    val value: String
)

data class ProfileGem(
    val title: String,
    val description: String
)

/**
 * who: authenticated users
 * what: displays the user's profile information and account details
 * when: user navigates to the Profile tab
 */
@Composable
fun Screen5Profile(
    profileState: ProfileState,
    onEditProfileClick: () -> Unit,
    onLogoutClick: () -> Unit,
    onNavigateToMap: () -> Unit = {},
    onNavigateToLeaderboard: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val user = (profileState as? ProfileState.Success)?.user

    val stats = listOf(
        ProfileStat("Points", user?.points?.toString() ?: "0"),
        ProfileStat("Gems", "0") // TODO: Query user's gems
    )

    val badges = if (user?.interests?.isNotEmpty() == true) {
        user.interests
    } else {
        listOf("Newcomer")
    }

    val recentGems = listOf(
        ProfileGem("Hidden Cafe", "Visited yesterday"),
        ProfileGem("Cheap Boba Spot", "Shared a discount"),
        ProfileGem("Study Rooftop", "Added a new gem")
    )

    Scaffold(
        modifier = modifier,
        bottomBar = {
            Column(
                modifier = Modifier.padding(horizontal = 24.dp)
            ) {
                GemieButton(
                    text = "Edit Profile",
                    onClick = onEditProfileClick
                )

                Spacer(modifier = Modifier.height(8.dp))

                GemieButton(
                    text = "Logout",
                    onClick = onLogoutClick
                )

                Spacer(modifier = Modifier.height(8.dp))

                GemieBottomBar(
                    isProfile = true,
                    onNavigateToMap = onNavigateToMap,
                    onNavigateToLeaderboard = onNavigateToLeaderboard
                )
            }
        },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                Spacer(modifier = Modifier.height(24.dp))

                ProfileHeader(
                    fullName = user?.fullName ?: "Loading...",
                    username = if (user?.username?.isNotBlank() == true) "@${user.username}" else "@username"
                )

                Spacer(modifier = Modifier.height(24.dp))

                ProfileStatRow(stats = stats)

                Spacer(modifier = Modifier.height(24.dp))

                ProfileSectionTitle(title = "Achievements")

                Spacer(modifier = Modifier.height(12.dp))

                ProfileBadgeGrid(badges = badges)

                Spacer(modifier = Modifier.height(24.dp))

                ProfileSectionTitle(title = "Gem Statistics")

                Spacer(modifier = Modifier.height(12.dp))

                ProfileStatisticCard()

                Spacer(modifier = Modifier.height(24.dp))

                ProfileSectionTitle(title = "Recent Gems")

                Spacer(modifier = Modifier.height(8.dp))
            }

            items(recentGems) { gem ->
                GemieGemListItem(
                    title = gem.title,
                    description = gem.description
                )
            }


        }
    }
}

@Composable
fun ProfileHeader(fullName: String, username: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        GemieCircularImage(
            size = 100.dp,
            placeholderText = "IMG"
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = fullName,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = username,
            fontSize = 14.sp,
            color = Color.Gray
        )
    }
}

@Composable
fun ProfileStatRow(stats: List<ProfileStat>) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        stats.forEach { stat ->
            GemieStatCard(
                title = stat.title,
                value = stat.value,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun ProfileSectionTitle(title: String) {
    Text(
        text = title,
        modifier = Modifier.fillMaxWidth(),
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
        color = Color.Black
    )
}

@Composable
fun ProfileBadgeGrid(badges: List<String>) {
    Column(
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            badges.take(3).forEach { badge ->
                GemieBadgeChip(text = badge)
            }
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            badges.drop(3).forEach { badge ->
                GemieBadgeChip(text = badge)
            }
        }
    }
}

@Composable
fun ProfileStatisticCard() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, Color.LightGray, RoundedCornerShape(12.dp)),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.Transparent
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "You visited 12 hidden gems this month.",
                fontSize = 15.sp,
                color = Color.Black,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Keep sharing gems and discounts to earn more points.",
                fontSize = 14.sp,
                color = Color.Gray
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 740)
@Composable
fun Screen5ProfilePreview() {
    GemieTheme {
        Screen5Profile(
            profileState = ProfileState.Success(User(fullName = "Preview User", username = "preview", points = 128)),
            onEditProfileClick = {},
            onLogoutClick = {}
        )
    }
}