// Drop this file into your iOS app target and replace `ComposeApp` with the name of the Kotlin
// framework that exports janus-ui. Then call `JanusRenderers.registerAll()` once at startup,
// before any Janus composable is shown.
import ComposeApp
import JanusUI
import SwiftUI
import UIKit

enum JanusRenderers {
    static func registerAll() {
        let renderers = NativeComponentRenderers.shared
        renderers.appButton = AppButtonProvider()
        renderers.appTextField = AppTextFieldProvider()
        renderers.appCheckBox = AppCheckBoxProvider()
        renderers.appSearchBar = AppSearchBarProvider()
        renderers.appBasicAlertDialog = AppBasicAlertDialogProvider()
        renderers.appCircularProgressIndicator = AppCircularProgressIndicatorProvider()
        renderers.appDropDown = AppDropDownProvider()
        renderers.appEmptyScreen = AppEmptyScreenProvider()
        renderers.appErrorScreen = AppErrorScreenProvider()
        renderers.appFilterChip = AppFilterChipProvider()
        renderers.appKeyboard = AppKeyboardProvider()
        renderers.appListLoading = AppListLoadingProvider()
        renderers.appCodeTextField = AppCodeTextFieldProvider()
        renderers.appLabeledValue = AppLabeledValueProvider()
        renderers.appBackButton = AppBackButtonProvider()
        renderers.appTitle = AppTitleProvider()
        renderers.appNumberedListItem = AppNumberedListItemProvider()
        renderers.appProgressCircle = AppProgressCircleProvider()
        renderers.appLargeTextField = AppLargeTextFieldProvider()
        renderers.appIconTile = AppIconTileProvider()
        renderers.appStatusBadge = AppStatusBadgeProvider()
        renderers.appDivider = AppDividerProvider()
        renderers.appPromptCard = AppPromptCardProvider()
        renderers.appSnackbar = AppSnackbarProvider()
        renderers.appActionSheet = AppActionSheetProvider()
    }
}

private extension AppButtonStyle {
    func toNative() -> NativeAppButtonStyle {
        switch self {
        case .secondary: return .secondary
        case .destructive: return .destructive
        default: return .primary
        }
    }
}

private extension AppTextFieldIcon {
    func toNative() -> NativeAppTextFieldIcon {
        switch self {
        case .email: return .email
        case .lock: return .lock
        case .wallet: return .wallet
        case .badge: return .badge
        case .arrowDropDown: return .arrowDropDown
        default: return .person
        }
    }
}

final class AppButtonProvider: AppButtonRenderer {
    func makeViewController(text: String, enabled: Bool, loading: Bool, loadingText: String, style: AppButtonStyle, onClick: @escaping () -> Void) -> UIViewController {
        NativeHost.make(view(text, enabled, loading, loadingText, style, onClick))
    }

    func update(viewController: UIViewController, text: String, enabled: Bool, loading: Bool, loadingText: String, style: AppButtonStyle, onClick: @escaping () -> Void) {
        NativeHost.update(viewController, view(text, enabled, loading, loadingText, style, onClick))
    }

    private func view(_ text: String, _ enabled: Bool, _ loading: Bool, _ loadingText: String, _ style: AppButtonStyle, _ onClick: @escaping () -> Void) -> NativeAppButton {
        NativeAppButton(text: text, enabled: enabled, loading: loading, loadingText: loadingText, style: style.toNative(), onClick: onClick)
    }
}

final class AppTextFieldProvider: AppTextFieldRenderer {
    func makeViewController(label: String, value: String, placeholder: String, error: String?, singleLine: Bool, onValueChanged: @escaping (String) -> Void, keyboardType: String, passwordVisible: Bool, onTogglePasswordVisibility: (() -> Void)?, enabled: Bool, required: Bool, leadingIcon: AppTextFieldIcon?, trailingIcon: AppTextFieldIcon?) -> UIViewController {
        NativeHost.make(view(label, value, placeholder, error, onValueChanged, keyboardType, passwordVisible, onTogglePasswordVisibility, enabled, required, leadingIcon, trailingIcon))
    }

    func update(viewController: UIViewController, label: String, value: String, placeholder: String, error: String?, singleLine: Bool, onValueChanged: @escaping (String) -> Void, keyboardType: String, passwordVisible: Bool, onTogglePasswordVisibility: (() -> Void)?, enabled: Bool, required: Bool, leadingIcon: AppTextFieldIcon?, trailingIcon: AppTextFieldIcon?) {
        NativeHost.update(viewController, view(label, value, placeholder, error, onValueChanged, keyboardType, passwordVisible, onTogglePasswordVisibility, enabled, required, leadingIcon, trailingIcon))
    }

    private func view(_ label: String, _ value: String, _ placeholder: String, _ error: String?, _ onValueChanged: @escaping (String) -> Void, _ keyboardType: String, _ passwordVisible: Bool, _ onTogglePasswordVisibility: (() -> Void)?, _ enabled: Bool, _ required: Bool, _ leadingIcon: AppTextFieldIcon?, _ trailingIcon: AppTextFieldIcon?) -> NativeAppTextField {
        NativeAppTextField(label: label, value: value, placeholder: placeholder, error: error, onValueChanged: onValueChanged, keyboardTypeKey: keyboardType, passwordVisible: passwordVisible, onTogglePasswordVisibility: onTogglePasswordVisibility, enabled: enabled, required: required, leadingIcon: leadingIcon?.toNative(), trailingIcon: trailingIcon?.toNative())
    }
}

final class AppCheckBoxProvider: AppCheckBoxRenderer {
    func makeViewController(text: String, isSelected: Bool, onCheckChange: @escaping (KotlinBoolean) -> Void) -> UIViewController {
        NativeHost.make(view(text, isSelected, onCheckChange))
    }

    func update(viewController: UIViewController, text: String, isSelected: Bool, onCheckChange: @escaping (KotlinBoolean) -> Void) {
        NativeHost.update(viewController, view(text, isSelected, onCheckChange))
    }

    private func view(_ text: String, _ isSelected: Bool, _ onCheckChange: @escaping (KotlinBoolean) -> Void) -> NativeAppCheckBox {
        NativeAppCheckBox(text: text, isSelected: isSelected, onCheckChange: { onCheckChange(KotlinBoolean(bool: $0)) })
    }
}

final class AppSearchBarProvider: AppSearchBarRenderer {
    func makeViewController(placeHolder: String, query: String, onSearch: @escaping (String) -> Void) -> UIViewController {
        NativeHost.make(NativeAppSearchBar(placeHolder: placeHolder, query: query, onSearch: onSearch))
    }

    func update(viewController: UIViewController, placeHolder: String, query: String, onSearch: @escaping (String) -> Void) {
        NativeHost.update(viewController, NativeAppSearchBar(placeHolder: placeHolder, query: query, onSearch: onSearch))
    }
}

final class AppBasicAlertDialogProvider: AppBasicAlertDialogRenderer {
    private var hostingController: UIHostingController<NativeAppAlertDialog>?

    func present(title: String, message: String, confirmLabel: String, onDismiss: @escaping () -> Void, onConfirm: (() -> Void)?) {
        let scenes = UIApplication.shared.connectedScenes.compactMap { $0 as? UIWindowScene }
        guard var top = scenes.flatMap(\.windows).first(where: \.isKeyWindow)?.rootViewController else { return }
        while let presented = top.presentedViewController { top = presented }

        let hosting = UIHostingController(rootView: NativeAppAlertDialog(title: title, message: message, confirmLabel: confirmLabel, onDismiss: onDismiss, onConfirm: onConfirm))
        hosting.view.backgroundColor = .clear
        hosting.modalPresentationStyle = .overFullScreen
        hostingController = hosting
        top.present(hosting, animated: false)
    }

    func dismiss() {
        hostingController?.dismiss(animated: false)
        hostingController = nil
    }
}

final class AppCircularProgressIndicatorProvider: AppCircularProgressIndicatorRenderer {
    func makeViewController() -> UIViewController {
        NativeHost.make(NativeAppCircularProgressIndicator())
    }
}

final class AppDropDownProvider: AppDropDownRenderer {
    func makeViewController(label: String, optionLabels: [String], selectedText: String, hasSelection: Bool, error: String?, placeholder: String, onOptionSelected: @escaping (KotlinInt) -> Void) -> UIViewController {
        NativeHost.make(view(label, optionLabels, selectedText, hasSelection, error, placeholder, onOptionSelected))
    }

    func update(viewController: UIViewController, label: String, optionLabels: [String], selectedText: String, hasSelection: Bool, error: String?, placeholder: String, onOptionSelected: @escaping (KotlinInt) -> Void) {
        NativeHost.update(viewController, view(label, optionLabels, selectedText, hasSelection, error, placeholder, onOptionSelected))
    }

    private func view(_ label: String, _ optionLabels: [String], _ selectedText: String, _ hasSelection: Bool, _ error: String?, _ placeholder: String, _ onOptionSelected: @escaping (KotlinInt) -> Void) -> NativeAppDropDown {
        NativeAppDropDown(label: label, optionLabels: optionLabels, selectedText: selectedText, hasSelection: hasSelection, error: error, placeholder: placeholder, onOptionSelected: { onOptionSelected(KotlinInt(int: Int32($0))) })
    }
}

final class AppEmptyScreenProvider: AppEmptyScreenRenderer {
    func makeViewController(message: String, iconName: String, tone: String, actionLabel: String?, onAction: @escaping () -> Void) -> UIViewController {
        NativeHost.make(NativeAppEmptyScreen(message: message, iconName: iconName, toneKey: tone, actionLabel: actionLabel, onAction: onAction))
    }

    func update(viewController: UIViewController, message: String, iconName: String, tone: String, actionLabel: String?, onAction: @escaping () -> Void) {
        NativeHost.update(viewController, NativeAppEmptyScreen(message: message, iconName: iconName, toneKey: tone, actionLabel: actionLabel, onAction: onAction))
    }
}

final class AppErrorScreenProvider: AppErrorScreenRenderer {
    func makeViewController(message: String, retryLabel: String, iconName: String, onRetry: @escaping () -> Void) -> UIViewController {
        NativeHost.make(NativeAppErrorScreen(message: message, retryLabel: retryLabel, iconName: iconName, onRetry: onRetry))
    }

    func update(viewController: UIViewController, message: String, retryLabel: String, iconName: String, onRetry: @escaping () -> Void) {
        NativeHost.update(viewController, NativeAppErrorScreen(message: message, retryLabel: retryLabel, iconName: iconName, onRetry: onRetry))
    }
}

final class AppFilterChipProvider: AppFilterChipRenderer {
    func makeViewController(text: String, isSelected: Bool, onClick: @escaping () -> Void) -> UIViewController {
        NativeHost.make(NativeAppFilterChip(text: text, isSelected: isSelected, onClick: onClick))
    }

    func update(viewController: UIViewController, text: String, isSelected: Bool, onClick: @escaping () -> Void) {
        NativeHost.update(viewController, NativeAppFilterChip(text: text, isSelected: isSelected, onClick: onClick))
    }
}

final class AppKeyboardProvider: AppKeyboardRenderer {
    func makeViewController(enabled: Bool, onKey: @escaping (String) -> Void, onDelete: @escaping () -> Void) -> UIViewController {
        NativeHost.make(NativeAppKeyboard(enabled: enabled, onKey: onKey, onDelete: onDelete))
    }

    func update(viewController: UIViewController, enabled: Bool, onKey: @escaping (String) -> Void, onDelete: @escaping () -> Void) {
        NativeHost.update(viewController, NativeAppKeyboard(enabled: enabled, onKey: onKey, onDelete: onDelete))
    }
}

final class AppListLoadingProvider: AppListLoadingRenderer {
    func makeViewController(rows: Int32) -> UIViewController {
        NativeHost.make(NativeAppListLoading(rows: Int(rows)))
    }

    func update(viewController: UIViewController, rows: Int32) {
        NativeHost.update(viewController, NativeAppListLoading(rows: Int(rows)))
    }
}

final class AppCodeTextFieldProvider: AppCodeTextFieldRenderer {
    func makeViewController(value: String, length: Int32, enabled: Bool, readOnly: Bool, obscureText: Bool, circular: Bool, numeric: Bool, onValueChange: @escaping (String) -> Void) -> UIViewController {
        NativeHost.make(view(value, length, enabled, readOnly, obscureText, circular, numeric, onValueChange))
    }

    func update(viewController: UIViewController, value: String, length: Int32, enabled: Bool, readOnly: Bool, obscureText: Bool, circular: Bool, numeric: Bool, onValueChange: @escaping (String) -> Void) {
        NativeHost.update(viewController, view(value, length, enabled, readOnly, obscureText, circular, numeric, onValueChange))
    }

    private func view(_ value: String, _ length: Int32, _ enabled: Bool, _ readOnly: Bool, _ obscureText: Bool, _ circular: Bool, _ numeric: Bool, _ onValueChange: @escaping (String) -> Void) -> NativeAppCodeTextField {
        NativeAppCodeTextField(value: value, length: Int(length), enabled: enabled, readOnly: readOnly, obscureText: obscureText, circular: circular, numeric: numeric, onValueChange: onValueChange)
    }
}

final class AppLabeledValueProvider: AppLabeledValueRenderer {
    func makeViewController(title: String, text: String) -> UIViewController {
        NativeHost.make(NativeAppLabeledValue(title: title, text: text))
    }

    func update(viewController: UIViewController, title: String, text: String) {
        NativeHost.update(viewController, NativeAppLabeledValue(title: title, text: text))
    }
}

final class AppBackButtonProvider: AppBackButtonRenderer {
    func makeViewController(contentDescription: String, inverted: Bool, onClick: @escaping () -> Void) -> UIViewController {
        NativeHost.make(NativeAppBackButton(contentDescription: contentDescription, inverted: inverted, onClick: onClick))
    }

    func update(viewController: UIViewController, contentDescription: String, inverted: Bool, onClick: @escaping () -> Void) {
        NativeHost.update(viewController, NativeAppBackButton(contentDescription: contentDescription, inverted: inverted, onClick: onClick))
    }
}

final class AppTitleProvider: AppTitleRenderer {
    func makeViewController(text: String, style: String, actionLabel: String?, onAction: @escaping () -> Void) -> UIViewController {
        NativeHost.make(NativeAppTitle(text: text, styleKey: style, actionLabel: actionLabel, onAction: onAction))
    }

    func update(viewController: UIViewController, text: String, style: String, actionLabel: String?, onAction: @escaping () -> Void) {
        NativeHost.update(viewController, NativeAppTitle(text: text, styleKey: style, actionLabel: actionLabel, onAction: onAction))
    }
}

final class AppNumberedListItemProvider: AppNumberedListItemRenderer {
    func makeViewController(index: String, text: String, isNumbered: Bool, onClick: @escaping () -> Void, onDelete: (() -> Void)?) -> UIViewController {
        NativeHost.make(NativeAppNumberedListItem(index: index, text: text, isNumbered: isNumbered, onClick: onClick, onDelete: onDelete))
    }

    func update(viewController: UIViewController, index: String, text: String, isNumbered: Bool, onClick: @escaping () -> Void, onDelete: (() -> Void)?) {
        NativeHost.update(viewController, NativeAppNumberedListItem(index: index, text: text, isNumbered: isNumbered, onClick: onClick, onDelete: onDelete))
    }
}

final class AppProgressCircleProvider: AppProgressCircleRenderer {
    func makeViewController(label: String, progress: Double, lineWidth: Double, onClick: (() -> Void)?) -> UIViewController {
        NativeHost.make(NativeAppProgressCircle(label: label, progress: progress, lineWidth: lineWidth, onClick: onClick))
    }

    func update(viewController: UIViewController, label: String, progress: Double, lineWidth: Double, onClick: (() -> Void)?) {
        NativeHost.update(viewController, NativeAppProgressCircle(label: label, progress: progress, lineWidth: lineWidth, onClick: onClick))
    }
}

final class AppLargeTextFieldProvider: AppLargeTextFieldRenderer {
    func makeViewController(value: String, placeholder: String, onValueChange: @escaping (String) -> Void, label: String, error: String?, required: Bool, enabled: Bool, minLines: Int32, counterText: String?, counterIsError: Bool) -> UIViewController {
        NativeHost.make(view(value, placeholder, onValueChange, label, error, required, enabled, minLines, counterText, counterIsError))
    }

    func update(viewController: UIViewController, value: String, placeholder: String, onValueChange: @escaping (String) -> Void, label: String, error: String?, required: Bool, enabled: Bool, minLines: Int32, counterText: String?, counterIsError: Bool) {
        NativeHost.update(viewController, view(value, placeholder, onValueChange, label, error, required, enabled, minLines, counterText, counterIsError))
    }

    private func view(_ value: String, _ placeholder: String, _ onValueChange: @escaping (String) -> Void, _ label: String, _ error: String?, _ required: Bool, _ enabled: Bool, _ minLines: Int32, _ counterText: String?, _ counterIsError: Bool) -> NativeAppLargeTextField {
        NativeAppLargeTextField(value: value, placeholder: placeholder, onValueChange: onValueChange, label: label, error: error, required: required, enabled: enabled, minLines: Int(minLines), counterText: counterText, counterIsError: counterIsError)
    }
}

final class AppIconTileProvider: AppIconTileRenderer {
    func makeViewController(iconName: String, tone: String, circular: Bool, contentDescription: String?) -> UIViewController {
        NativeHost.make(NativeAppIconTile(iconName: iconName, toneKey: tone, circular: circular, contentDescription: contentDescription))
    }

    func update(viewController: UIViewController, iconName: String, tone: String, circular: Bool, contentDescription: String?) {
        NativeHost.update(viewController, NativeAppIconTile(iconName: iconName, toneKey: tone, circular: circular, contentDescription: contentDescription))
    }
}

final class AppStatusBadgeProvider: AppStatusBadgeRenderer {
    func makeViewController(text: String, tone: String, iconName: String?) -> UIViewController {
        NativeHost.make(NativeAppStatusBadge(text: text, toneKey: tone, iconName: iconName))
    }

    func update(viewController: UIViewController, text: String, tone: String, iconName: String?) {
        NativeHost.update(viewController, NativeAppStatusBadge(text: text, toneKey: tone, iconName: iconName))
    }
}

final class AppDividerProvider: AppDividerRenderer {
    func makeViewController() -> UIViewController {
        NativeHost.make(NativeAppDivider())
    }
}

final class AppPromptCardProvider: AppPromptCardRenderer {
    func makeViewController(title: String, subtitle: String, actionLabel: String, iconName: String, tone: String, onClose: (() -> Void)?, onClick: @escaping () -> Void) -> UIViewController {
        NativeHost.make(NativeAppPromptCard(title: title, subtitle: subtitle, actionLabel: actionLabel, iconName: iconName, toneKey: tone, onClose: onClose, onClick: onClick))
    }

    func update(viewController: UIViewController, title: String, subtitle: String, actionLabel: String, iconName: String, tone: String, onClose: (() -> Void)?, onClick: @escaping () -> Void) {
        NativeHost.update(viewController, NativeAppPromptCard(title: title, subtitle: subtitle, actionLabel: actionLabel, iconName: iconName, toneKey: tone, onClose: onClose, onClick: onClick))
    }
}

final class AppSnackbarProvider: AppSnackbarRenderer {
    private let presenter = NativeToastPresenter()

    func show(message: String, isError: Bool, alignBottom: Bool, onDismiss: @escaping () -> Void) {
        presenter.show(message: message, isError: isError, alignBottom: alignBottom, onDismiss: onDismiss)
    }

    func hide() {
        presenter.hide()
    }
}

final class AppActionSheetProvider: AppActionSheetRenderer {
    private let presenter = NativeActionSheetPresenter()

    func present(title: String, message: String?, actionLabels: [String], destructiveActions: [KotlinBoolean], cancelLabel: String, onSelect: @escaping (KotlinInt) -> Void, onDismiss: @escaping () -> Void) {
        presenter.present(
            title: title,
            message: message,
            actionLabels: actionLabels,
            destructiveActions: destructiveActions.map(\.boolValue),
            cancelLabel: cancelLabel,
            onSelect: { onSelect(KotlinInt(int: Int32($0))) },
            onDismiss: onDismiss
        )
    }

    func dismiss() {
        presenter.dismiss()
    }
}
