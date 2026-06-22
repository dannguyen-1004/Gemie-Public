package com.example.gemie.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.gemie.R
import com.example.gemie.data.SavedGem
import com.example.gemie.ui.components.GemieBottomBar
import com.example.gemie.ui.components.GemieGemListItem
import com.example.gemie.ui.components.GemieSearchBar
import com.example.gemie.ui.components.GemieTextField
import com.example.gemie.ui.theme.GemieTheme

/**
 * who: map screen
 * what: holds the SavedGemsViewModel and feeds its gems list into the stateless content
 * when: the user is on the Map tab
 */
@Composable
fun Screen4Map(
    onGemClick: (String) -> Unit,
    onCreateGemClick: () -> Unit,
    onNavigateToLeaderboard: () -> Unit = {},
    onNavigateToProfile: () -> Unit = {},
    vm: com.example.gemie.ui.savedgems.SavedGemsViewModel = viewModel()
) {
    val gems by vm.gems.collectAsState()

    MapContent(
        gems = gems,
        onGemClick = onGemClick,
        onCreateGemClick = onCreateGemClick,
        onAddReview = { gemId, review -> vm.addReview(gemId, review) },
        onNavigateToLeaderboard = onNavigateToLeaderboard,
        onNavigateToProfile = onNavigateToProfile
    )
}

/**
 * who: map screen
 * what: lists all gems, lets the user add a review to a gem, and opens create gem via the FAB
 * when: rendering the Map tab
 */
@Composable
fun MapContent(
    gems: List<SavedGem>,
    onGemClick: (String) -> Unit,
    onCreateGemClick: () -> Unit,
    onAddReview: (String, String) -> Unit,
    onNavigateToLeaderboard: () -> Unit = {},
    onNavigateToProfile: () -> Unit = {}
) {
    var reviewTargetGemId by remember { mutableStateOf<String?>(null) }
    var searchQuery by remember { mutableStateOf("") }

    val filteredGems = if (searchQuery.isBlank()) {
        gems
    } else {
        gems.filter {
            it.destinationName.contains(searchQuery.trim(), ignoreCase = true)
        }
    }

    Scaffold(
        topBar = {
            GemieSearchBar(onSearch = { searchQuery = it })
        },
        bottomBar = {
            GemieBottomBar(
                isMap = true,
                onNavigateToLeaderboard = onNavigateToLeaderboard,
                onNavigateToProfile = onNavigateToProfile
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onCreateGemClick) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_add),
                    contentDescription = "Create Gem"
                )
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp)
            ) {
                items(filteredGems, key = { it.id }) { gem ->
                    GemieGemListItem(
                        title = gem.destinationName,
                        description = "${gem.pointCount} pts • ${gem.reviews.size} reviews",
                        modifier = Modifier.clickable {
                            onGemClick(gem.id)
                        }
                    )

                    TextButton(onClick = { reviewTargetGemId = gem.id }) {
                        Text("Add Review")
                    }
                }
            }
        }
    }

    val targetGemId = reviewTargetGemId
    if (targetGemId != null) {
        var reviewText by remember { mutableStateOf("") }

        AlertDialog(
            onDismissRequest = { reviewTargetGemId = null },
            title = { Text("Add Review") },
            text = {
                GemieTextField(
                    value = reviewText,
                    onValueChange = { reviewText = it },
                    placeholder = "Write a review",
                    singleLine = false
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onAddReview(targetGemId, reviewText)
                        reviewTargetGemId = null
                    },
                    enabled = reviewText.isNotBlank()
                ) {
                    Text("Add")
                }
            },
            dismissButton = {
                TextButton(onClick = { reviewTargetGemId = null }) {
                    Text("Cancel")
                }
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun Screen4MapPreview() {
    GemieTheme {
        MapContent(
            gems = listOf(
                SavedGem(id = "1", destinationName = "Hidden Cafe", pointCount = 12),
                SavedGem(id = "2", destinationName = "Rooftop Garden", pointCount = 5)
            ),
            onGemClick = {},
            onCreateGemClick = {},
            onAddReview = { _, _ -> }
        )
    }
}