package dev.janus.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
internal fun ComposeAppTitle(
    text: String,
    modifier: Modifier,
    style: AppTitleStyle,
    actionLabel: String?,
    onAction: () -> Unit,
) {
    val typography = MaterialTheme.typography
    val textStyle: TextStyle =
        when (style) {
            AppTitleStyle.LARGE ->
                typography.headlineLarge.copy(fontWeight = FontWeight.Bold, fontSize = 32.sp, letterSpacing = (-0.5).sp)
            AppTitleStyle.SECTION -> typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
            AppTitleStyle.GROUP ->
                typography.labelLarge.copy(fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.mutedText)
            AppTitleStyle.TOP_BAR -> typography.titleMedium.copy(fontWeight = FontWeight.Medium)
        }
    val minHeight =
        when (style) {
            AppTitleStyle.LARGE -> 52.dp
            AppTitleStyle.SECTION -> 40.dp
            AppTitleStyle.GROUP, AppTitleStyle.TOP_BAR -> 0.dp
        }
    val rowModifier =
        if (style == AppTitleStyle.TOP_BAR) modifier else modifier.fillMaxWidth()

    Row(
        modifier =
            rowModifier
                .heightIn(min = minHeight)
                .then(if (style == AppTitleStyle.GROUP) Modifier.padding(start = 4.dp, bottom = 8.dp) else Modifier),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = text,
            modifier =
                Modifier
                    .then(if (style == AppTitleStyle.TOP_BAR) Modifier else Modifier.weight(1f))
                    .semantics { heading() },
            style = textStyle,
        )
        if (actionLabel != null) {
            Text(
                text = actionLabel,
                modifier =
                    Modifier
                        .clip(MaterialTheme.shapes.small)
                        .pressable(onClick = onAction)
                        .padding(horizontal = 4.dp, vertical = 10.dp),
                style = typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                color = MaterialTheme.colorScheme.primary,
            )
        }
    }
}
