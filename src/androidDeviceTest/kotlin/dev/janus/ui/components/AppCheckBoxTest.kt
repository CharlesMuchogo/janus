package dev.janus.ui.components

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.runComposeUiTest
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

@OptIn(ExperimentalTestApi::class)
class AppCheckBoxTest {
    @Test
    fun clickingUnselectedInvokesOnCheckChangeWithTrue() =
        runComposeUiTest {
            var isSelected = false

            setContent {
                AppCheckBox(
                    text = "Dark theme",
                    isSelected = isSelected,
                    onCheckChange = { isSelected = it },
                )
            }

            onNodeWithText("Dark theme").performClick()

            assertTrue(isSelected)
        }

    @Test
    fun clickingSelectedInvokesOnCheckChangeWithFalse() =
        runComposeUiTest {
            var isSelected = true

            setContent {
                AppCheckBox(
                    text = "Dark theme",
                    isSelected = isSelected,
                    onCheckChange = { isSelected = it },
                )
            }

            onNodeWithText("Dark theme").performClick()

            assertFalse(isSelected)
        }
}
