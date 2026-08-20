package dev.janus.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.viewinterop.UIKitViewController

private fun KeyboardType.toRendererKey(): String =
    when (this) {
        KeyboardType.Email -> "email"
        KeyboardType.Phone -> "phone"
        KeyboardType.Number -> "number"
        KeyboardType.Password -> "password"
        KeyboardType.NumberPassword -> "numberPassword"
        KeyboardType.Decimal -> "decimal"
        else -> "text"
    }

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
    val renderer = NativeComponentRenderers.appTextField
    if (renderer == null) {
        MissingRendererPlaceholder(modifier, "AppTextField")
        return
    }

    val keyboardTypeKey = keyboardType.toRendererKey()

    UIKitViewController(
        factory = {
            renderer.makeViewController(
                label,
                value,
                placeholder,
                error,
                singleLine,
                onValueChanged,
                keyboardTypeKey,
                passwordVisible,
                onTogglePasswordVisibility,
                enabled,
                required,
                leadingIcon,
                trailingIcon,
            )
        },
        modifier = modifier.fillMaxWidth(),
        update = { viewController ->
            renderer.update(
                viewController,
                label,
                value,
                placeholder,
                error,
                singleLine,
                onValueChanged,
                keyboardTypeKey,
                passwordVisible,
                onTogglePasswordVisibility,
                enabled,
                required,
                leadingIcon,
                trailingIcon,
            )
        },
    )
}
