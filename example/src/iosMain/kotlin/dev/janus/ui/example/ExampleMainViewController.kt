package dev.janus.ui.example

import androidx.compose.ui.window.ComposeUIViewController

/**
 * Entry point for embedding the example app on iOS. The host Xcode app must register native
 * renderers before presenting this, e.g. with ios/Templates/JanusRendererProviders.swift.
 */
fun ExampleMainViewController() = ComposeUIViewController { ExampleApp() }
