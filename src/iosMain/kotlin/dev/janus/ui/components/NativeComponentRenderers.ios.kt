package dev.janus.ui.components

import platform.UIKit.UIViewController

/**
 * Kotlin/Native can't instantiate SwiftUI directly, so each native component is rendered by a
 * Swift-implemented renderer that the consuming app registers at startup, before any of these
 * composables are first used.
 */
interface AppButtonRenderer {
    fun makeViewController(
        text: String,
        enabled: Boolean,
        loading: Boolean,
        loadingText: String,
        style: AppButtonStyle,
        onClick: () -> Unit,
    ): UIViewController

    fun update(
        viewController: UIViewController,
        text: String,
        enabled: Boolean,
        loading: Boolean,
        loadingText: String,
        style: AppButtonStyle,
        onClick: () -> Unit,
    )
}

interface AppTextFieldRenderer {
    fun makeViewController(
        label: String,
        value: String,
        placeholder: String,
        error: String?,
        singleLine: Boolean,
        onValueChanged: (String) -> Unit,
        keyboardType: String,
        passwordVisible: Boolean,
        onTogglePasswordVisibility: (() -> Unit)?,
        enabled: Boolean,
        required: Boolean,
        leadingIcon: AppTextFieldIcon?,
        trailingIcon: AppTextFieldIcon?,
    ): UIViewController

    fun update(
        viewController: UIViewController,
        label: String,
        value: String,
        placeholder: String,
        error: String?,
        singleLine: Boolean,
        onValueChanged: (String) -> Unit,
        keyboardType: String,
        passwordVisible: Boolean,
        onTogglePasswordVisibility: (() -> Unit)?,
        enabled: Boolean,
        required: Boolean,
        leadingIcon: AppTextFieldIcon?,
        trailingIcon: AppTextFieldIcon?,
    )
}

interface AppCheckBoxRenderer {
    fun makeViewController(
        text: String,
        isSelected: Boolean,
        onCheckChange: (Boolean) -> Unit,
    ): UIViewController

    fun update(
        viewController: UIViewController,
        text: String,
        isSelected: Boolean,
        onCheckChange: (Boolean) -> Unit,
    )
}

/**
 * Unlike the other components, an alert dialog isn't embedded inline in the layout tree - it's
 * presented modally over whatever is currently on screen, so the bridge is present/dismiss rather
 * than a persistent embedded view controller.
 */
interface AppBasicAlertDialogRenderer {
    fun present(
        title: String,
        message: String,
        confirmLabel: String,
        onDismiss: () -> Unit,
        onConfirm: (() -> Unit)?,
    )

    fun dismiss()
}

interface AppSearchBarRenderer {
    fun makeViewController(
        placeHolder: String,
        query: String,
        onSearch: (String) -> Unit,
    ): UIViewController

    fun update(
        viewController: UIViewController,
        placeHolder: String,
        query: String,
        onSearch: (String) -> Unit,
    )
}

/** Set from iosApp at app startup once the SwiftUI-backed renderers are constructed. */
object NativeComponentRenderers {
    var appButton: AppButtonRenderer? = null
    var appTextField: AppTextFieldRenderer? = null
    var appCheckBox: AppCheckBoxRenderer? = null
    var appBasicAlertDialog: AppBasicAlertDialogRenderer? = null
    var appSearchBar: AppSearchBarRenderer? = null
}
