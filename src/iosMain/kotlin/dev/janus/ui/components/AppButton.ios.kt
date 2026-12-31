package dev.janus.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.UIKitViewController

@Composable
actual fun AppButton(
    text: String,
    enabled: Boolean,
    loading: Boolean,
    loadingText: String,
    style: AppButtonStyle,
    modifier: Modifier,
    onClick: () -> Unit,
) {
    val renderer = NativeComponentRenderers.appButton
    if (renderer == null) {
        warnMissingRenderer("AppButton")
        ComposeAppButton(text = text, enabled = enabled, loading = loading, loadingText = loadingText, style = style, modifier = modifier, onClick = onClick)
        return
    }

    val alphaBinding = rememberNativeAlphaBinding()

    UIKitViewController(
        properties = NativeOverlayProperties,
        factory = { alphaBinding.attach(renderer.makeViewController(text, enabled, loading, loadingText, style, onClick)) },
        modifier = modifier.fillMaxWidth().height(54.dp),
        update = { viewController ->
            renderer.update(viewController, text, enabled, loading, loadingText, style, onClick)
        },
    )
}
