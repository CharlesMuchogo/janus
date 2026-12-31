package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType

@Composable
actual fun AppTextField(
    label: String,
    value: String,
    placeholder: String,
    error: String?,
    singleLine: Boolean,
    onValueChanged: (String) -> Unit,
    keyboardType: KeyboardType,
    passwordVisible: Boolean,
    onTogglePasswordVisibility: (() -> Unit)?,
    enabled: Boolean,
    required: Boolean,
    imeAction: ImeAction,
    modifier: Modifier,
    leadingIcon: AppTextFieldIcon?,
    trailingIcon: AppTextFieldIcon?,
) {
    ComposeAppTextField(
        label = label,
        value = value,
        placeholder = placeholder,
        error = error,
        singleLine = singleLine,
        onValueChanged = onValueChanged,
        keyboardType = keyboardType,
        passwordVisible = passwordVisible,
        onTogglePasswordVisibility = onTogglePasswordVisibility,
        enabled = enabled,
        required = required,
        imeAction = imeAction,
        modifier = modifier,
        leadingIcon = leadingIcon,
        trailingIcon = trailingIcon,
    )
}
