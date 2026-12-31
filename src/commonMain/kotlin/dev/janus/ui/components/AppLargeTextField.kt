package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

internal data class CharacterCounter(
    val text: String,
    val isBelowMinimum: Boolean,
)

internal fun characterCounter(
    length: Int,
    minCharacters: Int,
    maxCharacters: Int?,
): CharacterCounter? {
    if (minCharacters <= 0 && maxCharacters == null) return null
    val isBelowMinimum = length < minCharacters
    val text =
        buildString {
            append(length)
            if (maxCharacters != null) append("/").append(maxCharacters)
            if (isBelowMinimum) append(" · min ").append(minCharacters)
        }
    return CharacterCounter(text, isBelowMinimum)
}

@Composable
fun AppLargeTextField(
    value: String,
    placeholder: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String = "",
    error: String? = null,
    required: Boolean = false,
    enabled: Boolean = true,
    minLines: Int = 6,
    minCharacters: Int = 0,
    maxCharacters: Int? = null,
) {
    PlatformLargeTextField(
        value = value,
        placeholder = placeholder,
        onValueChange = { input ->
            val capped = maxCharacters?.let { input.take(it) } ?: input
            if (capped != value) onValueChange(capped)
        },
        modifier = modifier,
        label = label,
        error = error,
        required = required,
        enabled = enabled,
        minLines = minLines,
        counter = characterCounter(value.length, minCharacters, maxCharacters),
    )
}

@Composable
internal expect fun PlatformLargeTextField(
    value: String,
    placeholder: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier,
    label: String,
    error: String?,
    required: Boolean,
    enabled: Boolean,
    minLines: Int,
    counter: CharacterCounter?,
)
