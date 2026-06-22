package com.example.gemie.ui.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.gemie.data.model.Gem
import com.example.gemie.data.viewmodel.GemViewModel
import com.example.gemie.ui.components.GemieButton
import com.example.gemie.ui.components.GemieImagePlaceholder
import com.example.gemie.ui.components.GemieTextField
import com.example.gemie.ui.theme.GemieTheme

/**
 * What: Lets the user create and share a new hidden gem.
 * Who: Used by logged-in users who want to post a new gem.
 * When: User opens the post/create gem screen.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Screen7CreateGem(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    gemViewModel: GemViewModel = viewModel()
) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var locationName by remember { mutableStateOf("") }
    var promotion by remember { mutableStateOf("") }

    val message by gemViewModel.message.collectAsState()

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text("Create Gem") },
                navigationIcon = {
                    IconButton(
                        onClick = onBackClick,
                        modifier = Modifier
                            .size(40.dp)
                            .border(1.dp, Color.LightGray, RoundedCornerShape(50))
                    ) {
                        Icon(
                            painter = painterResource(id = com.example.gemie.R.drawable.ic_arrow_back),
                            contentDescription = "Back",
                            tint = Color.DarkGray
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp)
        ) {
            GemieImagePlaceholder(text = "Upload Gem Photo")

            Spacer(modifier = Modifier.height(16.dp))

            GemieTextField(
                value = title,
                onValueChange = { title = it },
                placeholder = "Gem title"
            )

            Spacer(modifier = Modifier.height(12.dp))

            GemieTextField(
                value = locationName,
                onValueChange = { locationName = it },
                placeholder = "Location name"
            )

            Spacer(modifier = Modifier.height(12.dp))

            GemieTextField(
                value = description,
                onValueChange = { description = it },
                placeholder = "Description",
                singleLine = false,
                modifier = Modifier.height(110.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            GemieTextField(
                value = promotion,
                onValueChange = { promotion = it },
                placeholder = "Promotion or discount"
            )

            Spacer(modifier = Modifier.height(24.dp))

            GemieButton(
                text = "Post Gem",
                onClick = {
                    val gem = Gem(
                        title = title,
                        description = description,
                        locationName = locationName,
                        promotion = promotion
                    )

                    gemViewModel.addGem(gem)
                }
            )

            Spacer(modifier = Modifier.height(12.dp))

            if (message.isNotEmpty()) {
                Text(
                    text = message,
                    modifier = Modifier.fillMaxWidth(),
                    fontSize = 14.sp,
                    color = Color.Gray
                )
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 740)
@Composable
fun Screen7CreateGemPreview() {
    GemieTheme {
        Screen7CreateGem(
            onBackClick = {}
        )
    }
}