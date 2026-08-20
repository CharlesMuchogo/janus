package dev.janus.ui.components

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.runComposeUiTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

@OptIn(ExperimentalTestApi::class)
class AppTextFieldTest {
    @Test
    fun typingInvokesOnValueChanged() =
        runComposeUiTest {
            var value = ""

            setContent {
                AppTextField(
                    label = "Email",
                    value = value,
                    placeholder = "email@example.com",
                    error = null,
                    onValueChanged = { value = it },
                )
            }

            onNodeWithTag("email").performTextInput("a")

            assertEquals("a", value)
        }

    @Test
    fun errorMessageIsShownWhenPresent() =
        runComposeUiTest {
            setContent {
                AppTextField(
                    label = "Email",
                    value = "",
                    placeholder = "email@example.com",
                    error = "Invalid email",
                    onValueChanged = {},
                )
            }

            onAllNodesWithText("Invalid email").assertCountEquals(1)
        }

    @Test
    fun togglePasswordVisibilityCallbackFires() =
        runComposeUiTest {
            var toggled = false

            setContent {
                AppTextField(
                    label = "password",
                    value = "secret",
                    placeholder = "***",
                    error = null,
                    passwordVisible = false,
                    onTogglePasswordVisibility = { toggled = true },
                    onValueChanged = {},
                )
            }

            onNodeWithContentDescription("Show value").performClick()

            assertTrue(toggled)
        }
}
