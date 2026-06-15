package com.example.gemie.ui.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.gemie.ui.components.GemieBottomBar
import com.example.gemie.ui.components.GemieSearchBar

@Composable
fun Screen4Map() {
    var selectedGemName by remember { mutableStateOf("") }
    var selectedGemDescription by remember { mutableStateOf("") }
    var selectedGemInterests by remember { mutableStateOf("") }
    Scaffold(
        topBar = {GemieSearchBar(onSearch = {})},
        bottomBar = {GemieBottomBar(isMap = true)}
    ) { padding ->
        Box(modifier = Modifier
            .fillMaxSize()
            .padding(padding),
            contentAlignment = Alignment.BottomCenter
        ) {
            // card preview with image on the bottom, overlapping the map
            Card(
                modifier = Modifier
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
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // placeholder image area
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(120.dp)
                            .border(1.dp,Color.DarkGray)
                    )
                    Text(
                        text = selectedGemName.ifEmpty { "Gem Name" },
                        fontWeight = FontWeight.Bold
                    )
                    Text(text = selectedGemDescription.ifEmpty { "Description" })
                    Text(text = selectedGemInterests.ifEmpty { "Interests" })
                }
            }
        }
    }
}

@Preview
@Composable
fun Screen4MapPreview() {
    Screen4Map()
}