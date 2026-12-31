package dev.janus.ui.components

import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.EnterExitState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue

/**
 * Opacity applied to the native (SwiftUI) views of Janus components on iOS. Native views are drawn
 * above Compose, so they don't pick up alpha from Compose transitions; screens animated by
 * navigation should provide this, usually through [FadeNativeComponentsWithTransition]. It has no
 * effect on Android, where every component is plain Compose.
 */
val LocalNativeComponentAlpha = compositionLocalOf { 1f }

/**
 * Fades the native views inside [content] together with this enter/exit transition, e.g. a
 * navigation destination. Native views fade out quickly when leaving so they never cover the
 * incoming screen.
 */
@Composable
fun AnimatedVisibilityScope.FadeNativeComponentsWithTransition(
    enterDurationMillis: Int = 700,
    exitDurationMillis: Int = 150,
    content: @Composable () -> Unit,
) {
    val alpha by transition.animateFloat(
        transitionSpec = {
            tween(durationMillis = if (targetState == EnterExitState.Visible) enterDurationMillis else exitDurationMillis)
        },
        label = "nativeComponentAlpha",
    ) { state -> if (state == EnterExitState.Visible) 1f else 0f }
    CompositionLocalProvider(LocalNativeComponentAlpha provides alpha, content = content)
}
