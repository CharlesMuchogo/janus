import SwiftUI

public struct NativeAppErrorScreen: View {
    let message: String
    let retryLabel: String
    let iconName: String
    let onRetry: () -> Void

    public init(message: String, retryLabel: String, iconName: String, onRetry: @escaping () -> Void) {
        self.message = message
        self.retryLabel = retryLabel
        self.iconName = iconName
        self.onRetry = onRetry
    }

    public var body: some View {
        VStack(spacing: 12) {
            Image(systemName: iconName)
                .font(.system(size: 52))
                .foregroundColor(.red)
            Text(message)
                .font(.body.weight(.medium))
                .multilineTextAlignment(.center)
                .lineLimit(2)
            Button(retryLabel, action: onRetry)
                .buttonStyle(.borderedProminent)
                .buttonBorderShape(.capsule)
        }
        .padding(24)
        .frame(maxWidth: .infinity, maxHeight: .infinity)
    }
}
