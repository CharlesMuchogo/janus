package dev.janus.ui.components

data class TextFieldState(
    val text: String = "",
    val isSelected: Boolean = false,
    val error: String? = null,
)
