package dev.janus.ui.example

import androidx.compose.ui.window.ComposeUIViewController

/**
 * Entry point for embedding the example app on iOS, mirroring composeApp's own
 * MainViewController.kt. The host Xcode app must register native renderers (see
 * dev.janus.ui.components.NativeComponentRenderers) before presenting this, the same way
 * Lypa's iosApp/iOSApp.swift does.
 */
fun ExampleMainViewController() = ComposeUIViewController { ExampleApp() }
