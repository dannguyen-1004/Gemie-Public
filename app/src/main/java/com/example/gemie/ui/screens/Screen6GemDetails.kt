package com.example.gemie.ui.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.gemie.R
import com.example.gemie.data.model.Gem
import com.example.gemie.data.viewmodel.GemViewModel
import com.example.gemie.ui.components.*
import com.example.gemie.ui.theme.GemieTheme

@Composable
fun Screen6GemDetails(
    gemId: String,
    onBackClick: () -> Unit,
    onVerifyVisitClick: () -> Unit,
    modifier: Modifier = Modifier,
    gemViewModel: GemViewModel = viewModel()
) {
    val gem by gemViewModel.selectedGem.collectAsState()
    val message by gemViewModel.message.collectAsState()

    LaunchedEffect(gemId) {
        gemViewModel.loadGemById(gemId)
    }

    val tags = listOf("Vibe", "Budget", "Parking", "Hours", "Category", "Noise")

    Scaffold(
        modifier = modifier,
        topBar = {
            Column(modifier = Modifier.padding(horizontal = 24.dp)) {
                Spacer(modifier = Modifier.height(24.dp))
                TopGemDetailsBar(onBackClick = onBackClick)
            }
        },
        bottomBar = {
            Column(modifier = Modifier.padding(horizontal = 24.dp)) {
                GemieBottomBar(isProfile = true)
            }
        }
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

                GemTitleSection(gem = gem, message = message)

                Spacer(modifier = Modifier.height(16.dp))

                GemTagSection(tags = tags)

                Spacer(modifier = Modifier.height(20.dp))

                PromotionCard(gem = gem)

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
                .border(1.dp, Color.LightGray, RoundedCornerShape(50))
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
                .border(1.dp, Color.LightGray, RoundedCornerShape(50))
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
fun GemTitleSection(
    gem: Gem?,
    message: String
) {
    Column {
        Text(
            text = gem?.title ?: "Loading...",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = gem?.description ?: message,
            fontSize = 14.sp,
            color = Color.Gray
        )
    }
}

@Composable
fun GemTagSection(tags: List<String>) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            tags.take(4).forEach { tag ->
                GemieBadgeChip(text = tag)
            }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            tags.drop(4).forEach { tag ->
                GemieBadgeChip(text = tag)
            }
        }
    }
}

@Composable
fun PromotionCard(gem: Gem?) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, Color.LightGray, RoundedCornerShape(12.dp)),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Current Promotion",
                fontSize = 15.sp,
                color = Color.Black,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = gem?.promotion ?: "No promotion yet",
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
            gemId = "preview",
            onBackClick = {},
            onVerifyVisitClick = {}
        )
    }
}