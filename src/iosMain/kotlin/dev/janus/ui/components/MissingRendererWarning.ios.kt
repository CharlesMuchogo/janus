package dev.janus.ui.components

private val warnedComponents = mutableSetOf<String>()

/**
 * Called when the app hasn't registered a native renderer for a component (see
 * [NativeComponentRenderers]). The component then renders its Compose implementation instead,
 * which also keeps headless UI tests working, and a warning is logged once per component.
 */
internal fun warnMissingRenderer(componentName: String) {
    if (warnedComponents.add(componentName)) {
        println("Janus UI: no native renderer registered for $componentName, falling back to Compose.")
    }
}
