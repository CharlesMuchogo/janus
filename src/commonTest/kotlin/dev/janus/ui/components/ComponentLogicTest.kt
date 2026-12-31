package dev.janus.ui.components

import androidx.compose.ui.text.input.KeyboardType
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class ComponentLogicTest {
    @Test
    fun codeIsTrimmedToLength() {
        assertEquals("1234", sanitizeCode("123456", length = 4, digitsOnly = true))
    }

    @Test
    fun numericCodeDropsNonDigits() {
        assertEquals("1234", sanitizeCode("12-3 4", length = 6, digitsOnly = true))
    }

    @Test
    fun textCodeKeepsLetters() {
        assertEquals("AB12", sanitizeCode("AB12", length = 6, digitsOnly = false))
    }

    @Test
    fun onlyNumberKeyboardsAreNumeric() {
        assertTrue(KeyboardType.Number.isNumeric)
        assertTrue(KeyboardType.NumberPassword.isNumeric)
        assertFalse(KeyboardType.Text.isNumeric)
    }

    @Test
    fun counterIsHiddenWithoutLimits() {
        assertNull(characterCounter(length = 10, minCharacters = 0, maxCharacters = null))
    }

    @Test
    fun counterShowsLengthOverMaximum() {
        assertEquals(CharacterCounter("3/100", isBelowMinimum = false), characterCounter(3, 0, 100))
    }

    @Test
    fun counterFlagsTextBelowMinimum() {
        assertEquals(CharacterCounter("3/100 · min 20", isBelowMinimum = true), characterCounter(3, 20, 100))
    }

    @Test
    fun counterWithOnlyMinimumShowsLength() {
        assertEquals(CharacterCounter("25", isBelowMinimum = false), characterCounter(25, 20, null))
    }

    @Test
    fun keypadHasPhoneLayout() {
        assertEquals(listOf("1", "2", "3", "4", "5", "6", "7", "8", "9", "", "0", "delete"), KeyboardKeys)
    }
}
