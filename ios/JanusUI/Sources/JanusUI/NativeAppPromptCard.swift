import SwiftUI

public struct NativeAppPromptCard: View {
    let title: String
    let subtitle: String
    let actionLabel: String
    let iconName: String
    let toneKey: String
    let onClose: (() -> Void)?
    let onClick: () -> Void

    public init(
        title: String,
        subtitle: String,
        actionLabel: String,
        iconName: String,
        toneKey: String,
        onClose: (() -> Void)?,
        onClick: @escaping () -> Void
    ) {
        self.title = title
        self.subtitle = subtitle
        self.actionLabel = actionLabel
        self.iconName = iconName
        self.toneKey = toneKey
        self.onClose = onClose
        self.onClick = onClick
    }

    public var body: some View {
        HStack(spacing: 12) {
            NativeAppIconTile(iconName: iconName, toneKey: toneKey, contentDescription: nil)
                .frame(width: 40, height: 40)
            VStack(alignment: .leading, spacing: 2) {
                Text(title)
                    .font(.subheadline.weight(.semibold))
                Text(subtitle)
                    .font(.footnote)
                    .foregroundColor(.secondary)
                Text(actionLabel)
                    .font(.footnote.weight(.semibold))
                    .foregroundColor(.accentColor)
            }
            Spacer(minLength: 0)
            if let onClose {
                Button(action: onClose) {
                    Image(systemName: "xmark")
                        .font(.system(size: 14, weight: .semibold))
                        .foregroundColor(.secondary)
                        .frame(width: 44, height: 44)
                }
                .buttonStyle(.plain)
                .accessibilityLabel("Close")
            }
        }
        .padding(.leading, 14)
        .padding(.trailing, onClose == nil ? 14 : 4)
        .padding(.vertical, 12)
        .background(Color(.systemBackground))
        .clipShape(RoundedRectangle(cornerRadius: 16))
        .contentShape(RoundedRectangle(cornerRadius: 16))
        .onTapGesture(perform: onClick)
        .accessibilityAddTraits(.isButton)
    }
}
