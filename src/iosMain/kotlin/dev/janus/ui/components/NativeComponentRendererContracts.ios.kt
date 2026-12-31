package dev.janus.ui.components

import platform.UIKit.UIViewController

interface AppCircularProgressIndicatorRenderer {
    fun makeViewController(): UIViewController
}

interface AppDropDownRenderer {
    fun makeViewController(
        label: String,
        optionLabels: List<String>,
        selectedText: String,
        hasSelection: Boolean,
        error: String?,
        placeholder: String,
        onOptionSelected: (Int) -> Unit,
    ): UIViewController

    fun update(
        viewController: UIViewController,
        label: String,
        optionLabels: List<String>,
        selectedText: String,
        hasSelection: Boolean,
        error: String?,
        placeholder: String,
        onOptionSelected: (Int) -> Unit,
    )
}

interface AppEmptyScreenRenderer {
    fun makeViewController(
        message: String,
        iconName: String,
        tone: String,
        actionLabel: String?,
        onAction: () -> Unit,
    ): UIViewController

    fun update(
        viewController: UIViewController,
        message: String,
        iconName: String,
        tone: String,
        actionLabel: String?,
        onAction: () -> Unit,
    )
}

interface AppErrorScreenRenderer {
    fun makeViewController(
        message: String,
        retryLabel: String,
        iconName: String,
        onRetry: () -> Unit,
    ): UIViewController

    fun update(
        viewController: UIViewController,
        message: String,
        retryLabel: String,
        iconName: String,
        onRetry: () -> Unit,
    )
}

interface AppFilterChipRenderer {
    fun makeViewController(
        text: String,
        isSelected: Boolean,
        onClick: () -> Unit,
    ): UIViewController

    fun update(
        viewController: UIViewController,
        text: String,
        isSelected: Boolean,
        onClick: () -> Unit,
    )
}

interface AppKeyboardRenderer {
    fun makeViewController(
        enabled: Boolean,
        onKey: (String) -> Unit,
        onDelete: () -> Unit,
    ): UIViewController

    fun update(
        viewController: UIViewController,
        enabled: Boolean,
        onKey: (String) -> Unit,
        onDelete: () -> Unit,
    )
}

interface AppListLoadingRenderer {
    fun makeViewController(rows: Int): UIViewController

    fun update(
        viewController: UIViewController,
        rows: Int,
    )
}

interface AppCodeTextFieldRenderer {
    fun makeViewController(
        value: String,
        length: Int,
        enabled: Boolean,
        readOnly: Boolean,
        obscureText: Boolean,
        circular: Boolean,
        numeric: Boolean,
        onValueChange: (String) -> Unit,
    ): UIViewController

    fun update(
        viewController: UIViewController,
        value: String,
        length: Int,
        enabled: Boolean,
        readOnly: Boolean,
        obscureText: Boolean,
        circular: Boolean,
        numeric: Boolean,
        onValueChange: (String) -> Unit,
    )
}

interface AppLabeledValueRenderer {
    fun makeViewController(
        title: String,
        text: String,
    ): UIViewController

    fun update(
        viewController: UIViewController,
        title: String,
        text: String,
    )
}

interface AppBackButtonRenderer {
    fun makeViewController(
        contentDescription: String,
        inverted: Boolean,
        onClick: () -> Unit,
    ): UIViewController

    fun update(
        viewController: UIViewController,
        contentDescription: String,
        inverted: Boolean,
        onClick: () -> Unit,
    )
}

interface AppTitleRenderer {
    fun makeViewController(
        text: String,
        style: String,
        actionLabel: String?,
        onAction: () -> Unit,
    ): UIViewController

    fun update(
        viewController: UIViewController,
        text: String,
        style: String,
        actionLabel: String?,
        onAction: () -> Unit,
    )
}

interface AppNumberedListItemRenderer {
    fun makeViewController(
        index: String,
        text: String,
        isNumbered: Boolean,
        onClick: () -> Unit,
        onDelete: (() -> Unit)?,
    ): UIViewController

    fun update(
        viewController: UIViewController,
        index: String,
        text: String,
        isNumbered: Boolean,
        onClick: () -> Unit,
        onDelete: (() -> Unit)?,
    )
}

interface AppProgressCircleRenderer {
    fun makeViewController(
        label: String,
        progress: Double,
        lineWidth: Double,
        onClick: (() -> Unit)?,
    ): UIViewController

    fun update(
        viewController: UIViewController,
        label: String,
        progress: Double,
        lineWidth: Double,
        onClick: (() -> Unit)?,
    )
}

interface AppLargeTextFieldRenderer {
    fun makeViewController(
        value: String,
        placeholder: String,
        onValueChange: (String) -> Unit,
        label: String,
        error: String?,
        required: Boolean,
        enabled: Boolean,
        minLines: Int,
        counterText: String?,
        counterIsError: Boolean,
    ): UIViewController

    fun update(
        viewController: UIViewController,
        value: String,
        placeholder: String,
        onValueChange: (String) -> Unit,
        label: String,
        error: String?,
        required: Boolean,
        enabled: Boolean,
        minLines: Int,
        counterText: String?,
        counterIsError: Boolean,
    )
}

interface AppIconTileRenderer {
    fun makeViewController(
        iconName: String,
        tone: String,
        circular: Boolean,
        contentDescription: String?,
    ): UIViewController

    fun update(
        viewController: UIViewController,
        iconName: String,
        tone: String,
        circular: Boolean,
        contentDescription: String?,
    )
}

interface AppStatusBadgeRenderer {
    fun makeViewController(
        text: String,
        tone: String,
        iconName: String?,
    ): UIViewController

    fun update(
        viewController: UIViewController,
        text: String,
        tone: String,
        iconName: String?,
    )
}

interface AppDividerRenderer {
    fun makeViewController(): UIViewController
}

interface AppPromptCardRenderer {
    fun makeViewController(
        title: String,
        subtitle: String,
        actionLabel: String,
        iconName: String,
        tone: String,
        onClose: (() -> Unit)?,
        onClick: () -> Unit,
    ): UIViewController

    fun update(
        viewController: UIViewController,
        title: String,
        subtitle: String,
        actionLabel: String,
        iconName: String,
        tone: String,
        onClose: (() -> Unit)?,
        onClick: () -> Unit,
    )
}

interface AppSnackbarRenderer {
    fun show(
        message: String,
        isError: Boolean,
        alignBottom: Boolean,
        onDismiss: () -> Unit,
    )

    fun hide()
}

interface AppActionSheetRenderer {
    fun present(
        title: String,
        message: String?,
        actionLabels: List<String>,
        destructiveActions: List<Boolean>,
        cancelLabel: String,
        onSelect: (Int) -> Unit,
        onDismiss: () -> Unit,
    )

    fun dismiss()
}
