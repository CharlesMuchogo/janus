import SwiftUI

public enum NativeAppAlertDialogLogic {
    /// Confirming an alert always runs the confirm action (if any) before dismissing, matching
    /// the order the Android BasicAlertDialog implementation uses.
    public static func handleConfirm(onConfirm: (() -> Void)?, onDismiss: () -> Void) {
        onConfirm?()
        onDismiss()
    }
}

public struct NativeAppAlertDialog: View {
    let title: String
    let message: String
    let confirmLabel: String
    let onDismiss: () -> Void
    let onConfirm: (() -> Void)?

    @State private var isPresented = true

    public init(
        title: String,
        message: String,
        confirmLabel: String,
        onDismiss: @escaping () -> Void,
        onConfirm: (() -> Void)?
    ) {
        self.title = title
        self.message = message
        self.confirmLabel = confirmLabel
        self.onDismiss = onDismiss
        self.onConfirm = onConfirm
    }

    public var body: some View {
        Color.clear
            .alert(title, isPresented: $isPresented) {
                Button(confirmLabel) {
                    NativeAppAlertDialogLogic.handleConfirm(onConfirm: onConfirm, onDismiss: onDismiss)
                }
                Button("Cancel", role: .cancel) {
                    onDismiss()
                }
            } message: {
                Text(message)
            }
    }
}
