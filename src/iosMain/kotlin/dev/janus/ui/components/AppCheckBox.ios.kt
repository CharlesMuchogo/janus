package dev.janus.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.UIKitViewController

@Composable
actual fun AppCheckBox(
    modifier: Modifier,
    text: String,
    isSelected: Boolean,
    onCheckChange: (Boolean) -> Unit,
) {
    val renderer = NativeComponentRenderers.appCheckBox
    if (renderer == null) {
        warnMissingRenderer("AppCheckBox")
        ComposeAppCheckBox(modifier = modifier, text = text, isSelected = isSelected, onCheckChange = onCheckChange)
        return
    }

    val alphaBinding = rememberNativeAlphaBinding()

    UIKitViewController(
        properties = NativeOverlayProperties,
        factory = { alphaBinding.attach(renderer.makeViewController(text, isSelected, onCheckChange)) },
        modifier = modifier.fillMaxWidth(),
        update = { viewController -> renderer.update(viewController, text, isSelected, onCheckChange) },
    )
}
