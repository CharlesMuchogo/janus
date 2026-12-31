import SwiftUI

public struct NativeAppEmptyScreen: View {
    let message: String
    let iconName: String
    let tone: NativeTone
    let actionLabel: String?
    let onAction: () -> Void

    public init(message: String, iconName: String, toneKey: String, actionLabel: String?, onAction: @escaping () -> Void) {
        self.message = message
        self.iconName = iconName
        self.tone = NativeTone(key: toneKey)
        self.actionLabel = actionLabel
        self.onAction = onAction
    }

    public var body: some View {
        VStack(spacing: 12) {
            Image(systemName: iconName)
                .font(.system(size: 64, weight: .light))
                .foregroundColor(tone == .neutral ? .secondary.opacity(0.6) : tone.foreground)
            Text(message)
                .font(.body.weight(.medium))
                .multilineTextAlignment(.center)
                .lineLimit(2)
            if let actionLabel {
                Button(actionLabel, action: onAction)
                    .buttonStyle(.borderedProminent)
                    .buttonBorderShape(.capsule)
            }
        }
        .padding(24)
        .frame(maxWidth: .infinity, maxHeight: .infinity)
    }
}
