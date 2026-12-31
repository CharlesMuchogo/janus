package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
actual fun AppSearchBar(
    modifier: Modifier,
    placeHolder: String,
    query: String,
    onSearch: (String) -> Unit,
) {
    ComposeAppSearchBar(
        modifier = modifier,
        placeHolder = placeHolder,
        query = query,
        onSearch = onSearch,
    )
}
