package com.example.gemie.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.gemie.R

@Composable
fun GemieBottomBar(
    isMap: Boolean = false,
    isLeaderboard: Boolean = false,
    isProfile: Boolean = false,
    onNavigateToMap: () -> Unit = {},
    onNavigateToLeaderboard: () -> Unit = {},
    onNavigateToProfile: () -> Unit = {},
) {
    Column {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(Color.Gray)
        )
        Row(
            modifier = Modifier
                .clip(RectangleShape)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Column(
                modifier = Modifier
                    .padding(5.dp)
                    .clickable(onClick = onNavigateToMap),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_map),
                    contentDescription = null,
                    contentScale = ContentScale.Crop
                )
                if (isMap) {
                    Text("Map", fontWeight = Bold)
                } else {
                    Text("Map")
                }
            }
            Column(
                modifier = Modifier
                    .padding(5.dp)
                    .clickable(onClick = onNavigateToLeaderboard),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_leaderboard),
                    contentDescription = null,
                    contentScale = ContentScale.Crop
                )
                if (isLeaderboard) {
                    Text("Leaderboard", fontWeight = Bold)
                } else {
                    Text("Leaderboard")
                }
            }
            Column(
                modifier = Modifier
                    .padding(5.dp)
                    .clickable(onClick = onNavigateToProfile),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_account_box),
                    contentDescription = null,
                    contentScale = ContentScale.Crop
                )
                if (isProfile) {
                    Text("Profile", fontWeight = Bold)
                } else {
                    Text("Profile")
                }
            }
        }
    }
}

@Preview
@Composable
fun GemieBottomBarPreview() {
    GemieBottomBar(isMap = true)
}