import UIKit

public enum NativeActionSheetLogic {
    public static func isDestructive(index: Int, destructiveActions: [Bool]) -> Bool {
        destructiveActions.indices.contains(index) && destructiveActions[index]
    }
}

/// Presents a system action sheet (UIAlertController) over the top-most view controller.
public final class NativeActionSheetPresenter {
    private weak var alert: UIAlertController?

    public init() {}

    public func present(
        title: String,
        message: String?,
        actionLabels: [String],
        destructiveActions: [Bool],
        cancelLabel: String,
        onSelect: @escaping (Int) -> Void,
        onDismiss: @escaping () -> Void
    ) {
        dismiss()
        guard let presenter = UIApplication.janusTopViewController else { return }

        let alert = UIAlertController(title: title, message: message, preferredStyle: .actionSheet)
        for (index, label) in actionLabels.enumerated() {
            let style: UIAlertAction.Style =
                NativeActionSheetLogic.isDestructive(index: index, destructiveActions: destructiveActions) ? .destructive : .default
            alert.addAction(UIAlertAction(title: label, style: style) { _ in onSelect(index) })
        }
        alert.addAction(UIAlertAction(title: cancelLabel, style: .cancel) { _ in onDismiss() })

        if let popover = alert.popoverPresentationController {
            popover.sourceView = presenter.view
            popover.sourceRect = CGRect(x: presenter.view.bounds.midX, y: presenter.view.bounds.maxY, width: 0, height: 0)
            popover.permittedArrowDirections = []
        }

        presenter.present(alert, animated: true)
        self.alert = alert
    }

    public func dismiss() {
        defer { alert = nil }
        guard let alert, alert.presentingViewController != nil, !alert.isBeingDismissed else { return }
        alert.dismiss(animated: true)
    }
}
