package dev.janus.ui.components

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.runComposeUiTest
import kotlin.test.Test
import kotlin.test.assertEquals

@OptIn(ExperimentalTestApi::class)
class AppSearchBarTest {
    @Test
    fun typingInvokesOnSearch() =
        runComposeUiTest {
            var query = ""

            setContent {
                AppSearchBar(
                    placeHolder = "Search country",
                    query = query,
                    onSearch = { query = it },
                )
            }

            onNodeWithTag("app_search_bar").performTextInput("Ken")

            assertEquals("Ken", query)
        }

    @Test
    fun clearButtonInvokesOnSearchWithEmptyString() =
        runComposeUiTest {
            var query = "Kenya"
            var cleared = false

            setContent {
                AppSearchBar(
                    placeHolder = "Search country",
                    query = query,
                    onSearch = {
                        query = it
                        if (it.isEmpty()) cleared = true
                    },
                )
            }

            onNodeWithContentDescription("Clear").performClick()

            assertEquals(true, cleared)
        }
}
