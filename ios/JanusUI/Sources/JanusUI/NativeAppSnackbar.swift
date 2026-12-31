import SwiftUI
import UIKit

public struct NativeAppSnackbar: View {
    let message: String
    let isError: Bool
    let onTap: () -> Void

    public init(message: String, isError: Bool, onTap: @escaping () -> Void) {
        self.message = message
        self.isError = isError
        self.onTap = onTap
    }

    public var body: some View {
        let tone: NativeTone = isError ? .critical : .success
        HStack(spacing: 12) {
            Image(systemName: isError ? "exclamationmark.circle.fill" : "checkmark.circle.fill")
                .foregroundColor(tone.foreground)
            Text(message)
                .font(.footnote.weight(.semibold))
                .lineLimit(2)
                .frame(maxWidth: .infinity, alignment: .leading)
        }
        .padding(.horizontal, 16)
        .padding(.vertical, 14)
        .background(.regularMaterial, in: RoundedRectangle(cornerRadius: 16))
        .overlay(RoundedRectangle(cornerRadius: 16).stroke(tone.background, lineWidth: 2))
        .shadow(color: .black.opacity(0.12), radius: 12, y: 4)
        .onTapGesture(perform: onTap)
        .accessibilityAddTraits(.isButton)
    }
}

/// Shows a snackbar above all app content without blocking touches elsewhere on screen.
public final class NativeToastPresenter {
    private var hosting: UIHostingController<NativeAppSnackbar>?

    public init() {}

    public func show(message: String, isError: Bool, alignBottom: Bool, onDismiss: @escaping () -> Void) {
        hide()
        guard let window = UIApplication.janusKeyWindow else { return }

        let hosting = UIHostingController(rootView: NativeAppSnackbar(message: message, isError: isError, onTap: onDismiss))
        hosting.view.backgroundColor = .clear
        hosting.sizingOptions = .intrinsicContentSize
        hosting.view.translatesAutoresizingMaskIntoConstraints = false
        window.addSubview(hosting.view)

        let guide = window.safeAreaLayoutGuide
        NSLayoutConstraint.activate([
            hosting.view.leadingAnchor.constraint(equalTo: guide.leadingAnchor, constant: 12),
            hosting.view.trailingAnchor.constraint(equalTo: guide.trailingAnchor, constant: -12),
            alignBottom
                ? hosting.view.bottomAnchor.constraint(equalTo: guide.bottomAnchor, constant: -12)
                : hosting.view.topAnchor.constraint(equalTo: guide.topAnchor, constant: 12),
        ])

        hosting.view.alpha = 0
        hosting.view.transform = CGAffineTransform(translationX: 0, y: alignBottom ? 40 : -40)
        UIView.animate(withDuration: 0.3, delay: 0, usingSpringWithDamping: 0.85, initialSpringVelocity: 0) {
            hosting.view.alpha = 1
            hosting.view.transform = .identity
        }
        UINotificationFeedbackGenerator().notificationOccurred(isError ? .error : .success)
        UIAccessibility.post(notification: .announcement, argument: message)
        self.hosting = hosting
    }

    public func hide() {
        guard let view = hosting?.view else { return }
        hosting = nil
        UIView.animate(withDuration: 0.2, animations: { view.alpha = 0 }, completion: { _ in view.removeFromSuperview() })
    }
}
