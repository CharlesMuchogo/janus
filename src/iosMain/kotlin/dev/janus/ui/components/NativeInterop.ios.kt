package dev.janus.ui.components

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.viewinterop.UIKitInteropProperties

@OptIn(ExperimentalComposeUiApi::class)
internal val NativeOverlayProperties =
    UIKitInteropProperties(
        isNativeAccessibilityEnabled = true,
        placedAsOverlay = true,
    )
