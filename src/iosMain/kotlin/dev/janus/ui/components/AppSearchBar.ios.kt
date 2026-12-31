package dev.janus.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.UIKitViewController

@Composable
actual fun AppSearchBar(
    modifier: Modifier,
    placeHolder: String,
    query: String,
    onSearch: (String) -> Unit,
) {
    val renderer = NativeComponentRenderers.appSearchBar
    if (renderer == null) {
        warnMissingRenderer("AppSearchBar")
        ComposeAppSearchBar(modifier = modifier, placeHolder = placeHolder, query = query, onSearch = onSearch)
        return
    }

    val alphaBinding = rememberNativeAlphaBinding()

    UIKitViewController(
        properties = NativeOverlayProperties,
        factory = { alphaBinding.attach(renderer.makeViewController(placeHolder, query, onSearch)) },
        modifier = modifier.fillMaxWidth(),
        update = { viewController -> renderer.update(viewController, placeHolder, query, onSearch) },
    )
}
