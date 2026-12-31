package dev.janus.ui.components

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.UIKitViewController
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.useContents
import platform.CoreGraphics.CGSizeMake
import platform.UIKit.UIViewController

private const val UNBOUNDED_LENGTH = 10_000.0

internal enum class NativeSizing {
    FILL,
    FIT_HEIGHT,
    FIT_CONTENT,
}

@OptIn(ExperimentalForeignApi::class)
internal fun UIViewController.fittingSize(maxWidth: Dp): DpSize? {
    val boundedWidth = if (maxWidth.value.isFinite() && maxWidth.value > 0f) maxWidth.value.toDouble() else UNBOUNDED_LENGTH
    view.setNeedsLayout()
    view.layoutIfNeeded()
    return view.sizeThatFits(CGSizeMake(boundedWidth, UNBOUNDED_LENGTH)).useContents {
        if (width > 0.0 && height > 0.0 && width <= boundedWidth && height < UNBOUNDED_LENGTH) {
            DpSize(width.dp, height.dp)
        } else {
            null
        }
    }
}

@Composable
internal fun NativeHostedView(
    modifier: Modifier,
    sizing: NativeSizing,
    factory: () -> UIViewController,
    update: (UIViewController) -> Unit,
) {
    val alphaBinding = rememberNativeAlphaBinding()

    if (sizing == NativeSizing.FILL) {
        UIKitViewController(
            properties = NativeOverlayProperties,
            factory = { alphaBinding.attach(factory()) },
            modifier = modifier,
            update = update,
        )
        return
    }

    var measured by remember { mutableStateOf<DpSize?>(null) }
    val fitsHeightOnly = sizing == NativeSizing.FIT_HEIGHT

    BoxWithConstraints(modifier = if (fitsHeightOnly) modifier.fillMaxWidth() else modifier) {
        val availableWidth = maxWidth
        val sizeModifier =
            measured?.let { size ->
                if (fitsHeightOnly) Modifier.fillMaxWidth().height(size.height) else Modifier.size(size)
            } ?: if (fitsHeightOnly) Modifier.fillMaxWidth() else Modifier
        UIKitViewController(
            properties = NativeOverlayProperties,
            factory = { alphaBinding.attach(factory()) },
            modifier = sizeModifier,
            update = { viewController ->
                update(viewController)
                val fitted =
                    if (fitsHeightOnly) {
                        viewController.fittingHeight(availableWidth)?.let { DpSize(availableWidth, it) }
                    } else {
                        viewController.fittingSize(availableWidth)
                    }
                if (fitted != null && fitted != measured) measured = fitted
            },
        )
    }
}
