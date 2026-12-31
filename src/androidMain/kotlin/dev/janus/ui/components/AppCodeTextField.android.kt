package dev.janus.ui.components

import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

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
    val shape = if (style == AppCodeTextFieldStyle.CIRCLE) CircleShape else RoundedCornerShape(12.dp)
    val primary = MaterialTheme.colorScheme.primary

    BasicTextField(
        modifier = modifier.testTag("app_code_text_field"),
        value = value,
        singleLine = true,
        onValueChange = onValueChange,
        enabled = enabled,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        decorationBox = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                repeat(length) { index ->
                    val char = value.getOrNull(index)
                    val isFocused = value.length == index
                    Box(
                        modifier =
                            Modifier
                                .weight(1f, fill = false)
                                .widthIn(max = if (style == AppCodeTextFieldStyle.CIRCLE) 40.dp else 56.dp)
                                .fillMaxWidth()
                                .aspectRatio(1f)
                                .border(
                                    width = 1.dp,
                                    color = if (isFocused || char != null) primary else MaterialTheme.colorScheme.hairline,
                                    shape = shape,
                                ),
                        contentAlignment = Alignment.Center,
                    ) {
                        when {
                            char != null && obscureText ->
                                Box(Modifier.fillMaxSize().padding(10.dp).clip(CircleShape).background(primary))
                            char != null ->
                                Text(
                                    text = char.toString(),
                                    style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                                )
                            isFocused && enabled -> BlinkingCursor()
                        }
                    }
                }
            }
        },
    )
}

@Composable
private fun BlinkingCursor() {
    val cursorAlpha by rememberInfiniteTransition(label = "cursorTransition").animateFloat(
        initialValue = 1f,
        targetValue = 0f,
        animationSpec = infiniteRepeatable(animation = tween(durationMillis = 600)),
        label = "cursorAnimation",
    )
    Box(
        modifier =
            Modifier
                .width(2.dp)
                .height(24.dp)
                .alpha(cursorAlpha)
                .background(MaterialTheme.colorScheme.primary),
    )
}
