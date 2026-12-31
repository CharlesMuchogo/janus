package dev.janus.ui.components

import androidx.compose.material3.ColorScheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance

enum class AppTone {
    ACCENT,
    SUCCESS,
    WARNING,
    CRITICAL,
    NEUTRAL,
}

internal data class AppToneColors(
    val container: Color,
    val content: Color,
)

private val SuccessLight = Color(0xFF1B7F3B)
private val SuccessDark = Color(0xFF6FD28E)
private val WarningContainerLight = Color(0xFFFFF1D6)
private val WarningLight = Color(0xFF8A5300)
private val WarningDark = Color(0xFFFFB74D)

internal val ColorScheme.isLight: Boolean
    get() = background.luminance() > 0.5f

internal val ColorScheme.mutedText: Color
    get() = onBackground.copy(alpha = 0.64f)

internal val ColorScheme.hairline: Color
    get() = onBackground.copy(alpha = 0.08f)

internal fun AppTone.colors(scheme: ColorScheme): AppToneColors {
    val light = scheme.isLight
    return when (this) {
        AppTone.ACCENT -> AppToneColors(scheme.primary.copy(alpha = if (light) 0.14f else 0.22f), scheme.primary)
        AppTone.SUCCESS -> {
            val content = if (light) SuccessLight else SuccessDark
            AppToneColors(content.copy(alpha = if (light) 0.12f else 0.2f), content)
        }
        AppTone.WARNING ->
            if (light) {
                AppToneColors(WarningContainerLight, WarningLight)
            } else {
                AppToneColors(WarningDark.copy(alpha = 0.18f), WarningDark)
            }
        AppTone.CRITICAL -> AppToneColors(scheme.error.copy(alpha = 0.12f), scheme.error)
        AppTone.NEUTRAL -> AppToneColors(scheme.onBackground.copy(alpha = 0.06f), scheme.mutedText)
    }
}
