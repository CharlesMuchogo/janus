package dev.janus.ui.components

import platform.UIKit.UIViewController
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class NativeAlphaBindingTest {
    @Test
    fun alphaSetBeforeAttachIsAppliedOnAttach() {
        val binding = NativeAlphaBinding()
        binding.update(0.4f)

        val viewController = binding.attach(UIViewController())

        assertEquals(0.4, viewController.view.alpha, 0.001)
        assertFalse(viewController.view.hidden)
    }

    @Test
    fun zeroAlphaHidesTheViewSoItCannotTakeTouches() {
        val binding = NativeAlphaBinding()
        val viewController = binding.attach(UIViewController())

        binding.update(0f)
        assertTrue(viewController.view.hidden)

        binding.update(1f)
        assertFalse(viewController.view.hidden)
        assertEquals(1.0, viewController.view.alpha, 0.001)
    }
}
