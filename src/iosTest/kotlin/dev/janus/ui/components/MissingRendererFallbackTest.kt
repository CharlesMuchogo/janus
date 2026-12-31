package dev.janus.ui.components

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.v2.runComposeUiTest
import kotlin.test.Test
import kotlin.test.assertTrue

@OptIn(ExperimentalTestApi::class)
class MissingRendererFallbackTest {
    @Test
    fun componentsWithoutRenderersFallBackToCompose() =
        runComposeUiTest {
            var retried = false
            setContent {
                AppTitle(text = "Wallets", style = AppTitleStyle.LARGE)
                AppErrorScreen(message = "Network down", onRetry = { retried = true })
            }

            onNodeWithText("Wallets").assertIsDisplayed()
            onNodeWithText("Network down").assertIsDisplayed()
            onNodeWithText("Try again").performClick()
            assertTrue(retried)
        }
}
