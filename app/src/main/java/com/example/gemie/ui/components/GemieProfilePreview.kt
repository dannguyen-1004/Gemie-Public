package com.example.gemie.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Full-width row card for a single profile in the top-five list. Tapping the
 * card selects the profile, which drives the detail card below the list.
 */
@Composable
fun GemieProfilePreview(
    rank: Int,
    name: String,
    points: Int,
    modifier: Modifier = Modifier,
    selected: Boolean = false,
    imageRes: Int? = null,
    onClick: () -> Unit = {},
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        border = if (selected) BorderStroke(2.dp, Color.Black) else null
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "#$rank",
                fontWeight = Bold,
                fontSize = 16.sp,
                modifier = Modifier.width(36.dp)
            )
            GemieCircularImage(
                size = 44.dp,
                imageRes = imageRes,
                placeholderText = name.take(1).ifEmpty { "?" }
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(text = name, fontWeight = Bold)
                Text(text = "$points pts", color = Color.Gray, fontSize = 12.sp)
            }
        }
    }
}

@Preview
@Composable
fun GemieProfilePreviewPreview() {
    GemieProfilePreview(rank = 1, name = "Ruby", points = 980, selected = true)
}
