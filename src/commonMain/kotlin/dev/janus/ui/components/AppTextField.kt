package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType

enum class AppTextFieldIcon {
    EMAIL,
    LOCK,
    PERSON,
    WALLET,
    BADGE,
    ARROW_DROP_DOWN,
}

@Composable
expect fun AppTextField(
    label: String = "",
    value: String,
    placeholder: String,
    error: String?,
    singleLine: Boolean = true,
    onValueChanged: (String) -> Unit,
    keyboardType: KeyboardType = KeyboardType.Text,
    passwordVisible: Boolean = true,
    onTogglePasswordVisibility: (() -> Unit)? = null,
    enabled: Boolean = true,
    required: Boolean = false,
    imeAction: ImeAction = ImeAction.Next,
    modifier: Modifier = Modifier,
    leadingIcon: AppTextFieldIcon? = null,
    trailingIcon: AppTextFieldIcon? = null,
)
