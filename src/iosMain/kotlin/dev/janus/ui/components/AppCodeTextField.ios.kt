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
    obscureText: Boolean,
    style: AppCodeTextFieldStyle,
    keyboardType: KeyboardType,
    onValueChange: (String) -> Unit,
) {
    val renderer = NativeComponentRenderers.appCodeTextField
    if (renderer == null) {
        MissingRendererPlaceholder(modifier, "AppCodeTextField")
        return
    }

    val circular = style == AppCodeTextFieldStyle.CIRCLE
    val numeric = keyboardType.isNumeric
    NativeHostedView(
        modifier = modifier,
        sizing = NativeSizing.FIT_HEIGHT,
        factory = { renderer.makeViewController(value, length, enabled, obscureText, circular, numeric, onValueChange) },
        update = { viewController ->
            renderer.update(viewController, value, length, enabled, obscureText, circular, numeric, onValueChange)
        },
    )
}
