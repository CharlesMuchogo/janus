package dev.janus.ui.components

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.Dp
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
        warnMissingRenderer("AppTextField")
        ComposeAppTextField(label = label, value = value, placeholder = placeholder, error = error, singleLine = singleLine, onValueChanged = onValueChanged, keyboardType = keyboardType, passwordVisible = passwordVisible, onTogglePasswordVisibility = onTogglePasswordVisibility, enabled = enabled, required = required, imeAction = imeAction, modifier = modifier, leadingIcon = leadingIcon, trailingIcon = trailingIcon)
        return
    }

    val keyboardTypeKey = keyboardType.toRendererKey()
    var contentHeight by remember { mutableStateOf<Dp?>(null) }

    BoxWithConstraints(modifier = modifier.fillMaxWidth()) {
        val availableWidth = maxWidth
        val alphaBinding = rememberNativeAlphaBinding()
        UIKitViewController(
            properties = NativeOverlayProperties,
            factory = {
                alphaBinding.attach(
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
                    ),
                )
            },
            modifier = Modifier.fillMaxWidth().then(contentHeight?.let { Modifier.height(it) } ?: Modifier),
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
                val measured = viewController.fittingHeight(availableWidth)
                if (measured != null && measured != contentHeight) {
                    contentHeight = measured
                }
            },
        )
    }
}
