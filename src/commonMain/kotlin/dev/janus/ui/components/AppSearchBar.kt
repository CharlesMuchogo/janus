package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
expect fun AppSearchBar(
    modifier: Modifier = Modifier,
    placeHolder: String,
    query: String,
    onSearch: (String) -> Unit,
)
