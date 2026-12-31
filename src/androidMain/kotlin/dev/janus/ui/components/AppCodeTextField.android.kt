package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType

@Composable
internal actual fun PlatformCodeTextField(
    value: String,
    length: Int,
    modifier: Modifier,
    enabled: Boolean,
    readOnly: Boolean,
    obscureText: Boolean,
    style: AppCodeTextFieldStyle,
    keyboardType: KeyboardType,
    onValueChange: (String) -> Unit,
) {
    ComposePlatformCodeTextField(
        value = value,
        length = length,
        modifier = modifier,
        enabled = enabled,
        readOnly = readOnly,
        obscureText = obscureText,
        style = style,
        keyboardType = keyboardType,
        onValueChange = onValueChange,
    )
}
