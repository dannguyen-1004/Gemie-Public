package com.example.gemie.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.gemie.ui.theme.GemieTheme
import androidx.compose.material3.TextButton

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Screen3Home(
    onLogoutClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("gemie") },
                actions = {
                    // who: user
                    // what: logs out and returns to login screen
                    // when: logout button is clicked
                    TextButton(onClick = onLogoutClick) {
                        Text("Logout")
                    }
                }
            )
        },
        modifier = modifier
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "Welcome to gemie! (Home Screen Skeleton)")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Screen3HomePreview() {
    GemieTheme {
        Screen3Home(onLogoutClick = {})
    }
}
