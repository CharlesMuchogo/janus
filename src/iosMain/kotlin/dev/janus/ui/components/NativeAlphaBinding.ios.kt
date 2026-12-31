package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.remember
import platform.UIKit.UIViewController

/**
 * Applies [LocalNativeComponentAlpha] straight to a hosted view controller, so a fading screen
 * doesn't rebuild the SwiftUI content on every animation frame.
 */
internal class NativeAlphaBinding {
    private var controller: UIViewController? = null
    private var alpha = 1f

    fun attach(viewController: UIViewController): UIViewController {
        controller = viewController
        apply()
        return viewController
    }

    fun update(alpha: Float) {
        this.alpha = alpha
        apply()
    }

    private fun apply() {
        controller?.view?.let { view ->
            view.alpha = alpha.toDouble()
            view.hidden = alpha <= 0f
        }
    }
}

@Composable
internal fun rememberNativeAlphaBinding(): NativeAlphaBinding {
    val binding = remember { NativeAlphaBinding() }
    val alpha = LocalNativeComponentAlpha.current
    SideEffect { binding.update(alpha) }
    return binding
}
