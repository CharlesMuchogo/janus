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
    val renderer = NativeComponentRenderers.appCodeTextField
    if (renderer == null) {
        warnMissingRenderer("AppCodeTextField")
        ComposePlatformCodeTextField(value = value, length = length, modifier = modifier, enabled = enabled, readOnly = readOnly, obscureText = obscureText, style = style, keyboardType = keyboardType, onValueChange = onValueChange)
        return
    }

    val circular = style == AppCodeTextFieldStyle.CIRCLE
    val numeric = keyboardType.isNumeric
    NativeHostedView(
        modifier = modifier,
        sizing = NativeSizing.FIT_HEIGHT,
        factory = { renderer.makeViewController(value, length, enabled, readOnly, obscureText, circular, numeric, onValueChange) },
        update = { viewController ->
            renderer.update(viewController, value, length, enabled, readOnly, obscureText, circular, numeric, onValueChange)
        },
    )
}
