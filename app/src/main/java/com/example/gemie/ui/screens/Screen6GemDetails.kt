package com.example.gemie.ui.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.IconButton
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
import com.example.gemie.ui.components.GemieGemListItem
import com.example.gemie.ui.components.GemieImagePlaceholder
import com.example.gemie.ui.theme.GemieTheme
import androidx.compose.material3.Icon
import androidx.compose.ui.res.painterResource
import com.example.gemie.R

@Composable
fun Screen6GemDetails(
    onBackClick: () -> Unit,
    onVerifyVisitClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val tags = listOf(
        "Vibe",
        "Budget",
        "Parking",
        "Hours",
        "Category",
        "Noise"
    )

    Scaffold(
        modifier = modifier,
        topBar = {
            Column(
                modifier = Modifier.padding(horizontal = 24.dp)
            ) {
                Spacer(modifier = Modifier.height(24.dp))

                TopGemDetailsBar(
                    onBackClick = onBackClick
                )
            }

        },
        bottomBar = {
            Column(
                modifier = Modifier.padding(horizontal = 24.dp)
            ) {
                GemieBottomBar(
                    isProfile = true
                )
            }
        },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp)
        ) {
            item {

                Spacer(modifier = Modifier.height(16.dp))

                GemieImagePlaceholder(text = "GEM PHOTO")

                Spacer(modifier = Modifier.height(20.dp))

                GemTitleSection()

                Spacer(modifier = Modifier.height(16.dp))

                GemTagSection(tags = tags)

                Spacer(modifier = Modifier.height(20.dp))

                PromotionCard()

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "Friends Who Visited",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )

                Spacer(modifier = Modifier.height(8.dp))

                GemieGemListItem(
                    title = "Sophia",
                    description = "Visited this gem last week"
                )

                GemieGemListItem(
                    title = "Thanin",
                    description = "Shared a photo here"
                )

                Spacer(modifier = Modifier.height(24.dp))

                GemieButton(
                    text = "Verify Visit +1 pt",
                    onClick = onVerifyVisitClick
                )

                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@Composable
fun TopGemDetailsBar(
    onBackClick: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(
            onClick = onBackClick,
            modifier = Modifier
                .size(40.dp)
                .border(
                    1.dp,
                    Color.LightGray,
                    RoundedCornerShape(50)
                )
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_arrow_back),
                contentDescription = "Back",
                tint = Color.DarkGray
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        IconButton(
            onClick = { },
            modifier = Modifier
                .size(40.dp)
                .border(
                    1.dp,
                    Color.LightGray,
                    RoundedCornerShape(50)
                )
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_save_heart),
                contentDescription = "Save Gem",
                tint = Color.DarkGray
            )
        }
    }
}

@Composable
fun GemTitleSection() {
    Column {
        Text(
            text = "Hidden Cafe",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "A quiet local spot with good drinks, study tables, and student discounts.",
            fontSize = 14.sp,
            color = Color.Gray
        )
    }
}

@Composable
fun GemTagSection(tags: List<String>) {
    Column(
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            tags.take(4).forEach { tag ->
                GemieBadgeChip(text = tag)
            }
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            tags.drop(4).forEach { tag ->
                GemieBadgeChip(text = tag)
            }
        }
    }
}

@Composable
fun PromotionCard() {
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
                text = "Current Promotion",
                fontSize = 15.sp,
                color = Color.Black,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Show student ID for 10% off drinks.",
                fontSize = 14.sp,
                color = Color.Gray
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 740)
@Composable
fun Screen6GemDetailsPreview() {
    GemieTheme {
        Screen6GemDetails(
            onBackClick = {},
            onVerifyVisitClick = {}
        )
    }
}