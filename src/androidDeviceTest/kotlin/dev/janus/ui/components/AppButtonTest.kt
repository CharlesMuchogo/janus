package dev.janus.ui.components

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.runComposeUiTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

@OptIn(ExperimentalTestApi::class)
class AppButtonTest {
    @Test
    fun clickInvokesOnClickWhenEnabled() =
        runComposeUiTest {
            var clicked = false

            setContent {
                AppButton(
                    text = "Submit",
                    onClick = { clicked = true },
                )
            }

            onNodeWithText("Submit").performClick()

            assertTrue(clicked)
        }

    @Test
    fun loadingShowsLoadingTextInsteadOfText() =
        runComposeUiTest {
            setContent {
                AppButton(
                    text = "Submit",
                    loading = true,
                    loadingText = "Submitting....",
                    onClick = {},
                )
            }

            onAllNodesWithText("Submitting....").assertCountEquals(1)
        }

    @Test
    fun defaultTextIsSubmit() =
        runComposeUiTest {
            var submitted = 0

            setContent {
                AppButton(onClick = { submitted++ })
            }

            onNodeWithText("Submit").performClick()

            assertEquals(1, submitted)
        }
}
