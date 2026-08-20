package dev.janus.ui.components

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull

class TextFieldStateTest {
    @Test
    fun defaultsAreBlankUnselectedAndErrorFree() {
        val state = TextFieldState()

        assertEquals("", state.text)
        assertFalse(state.isSelected)
        assertNull(state.error)
    }

    @Test
    fun copyOverridesOnlyRequestedFields() {
        val state = TextFieldState(text = "Kenya", isSelected = true)

        val withError = state.copy(error = "Required")

        assertEquals("Kenya", withError.text)
        assertEquals(true, withError.isSelected)
        assertEquals("Required", withError.error)
    }
}
