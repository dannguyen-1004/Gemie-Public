package com.example.gemie.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.gemie.R

@Composable
fun GemieSearchBar(
    onSearch: (String) -> Unit, // The callback we fire when the user hits 'Search'
    modifier: Modifier = Modifier
) {
    // Local state to track what the user is currently typing
    var gemName by remember { mutableStateOf("") }

    Box(modifier = Modifier
        .padding(5.dp)
        .fillMaxWidth()
    ) {


        OutlinedTextField(
            value = gemName, // Bind the text box to our local state
            // Fire on every keystroke so the caller can filter live as the user types
            onValueChange = { gemName = it; onSearch(it) },
            modifier = modifier.fillMaxWidth(),
            placeholder = { Text("Filter gem...") },
            leadingIcon = {
                Icon(
                    painter = painterResource(id = R.drawable.ic_map_search),
                    contentDescription = "Search Icon"
                )
            },
            singleLine = true,

            keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(
                imeAction = androidx.compose.ui.text.input.ImeAction.Search
            ),

            keyboardActions = androidx.compose.foundation.text.KeyboardActions(
                onSearch = { onSearch(gemName) }
            )
        )
    }
}


@Preview(showBackground = true)
@Composable
fun GemieSearchBarPreview() {
    GemieSearchBar(onSearch = {})
}