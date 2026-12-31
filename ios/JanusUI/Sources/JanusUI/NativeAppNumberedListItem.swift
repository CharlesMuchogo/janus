import SwiftUI

public struct NativeAppNumberedListItem: View {
    let index: String
    let text: String
    let isNumbered: Bool
    let onClick: () -> Void
    let onDelete: (() -> Void)?

    public init(index: String, text: String, isNumbered: Bool, onClick: @escaping () -> Void, onDelete: (() -> Void)?) {
        self.index = index
        self.text = text
        self.isNumbered = isNumbered
        self.onClick = onClick
        self.onDelete = onDelete
    }

    public var body: some View {
        HStack(spacing: 8) {
            if isNumbered {
                Text(index)
                    .font(.caption)
                    .lineLimit(1)
                    .frame(width: 24, height: 24)
                    .overlay(Circle().stroke(Color.primary.opacity(0.4), lineWidth: 1))
            }
            Text(text)
                .font(.subheadline)
            Spacer(minLength: 8)
            if let onDelete {
                Button(action: onDelete) {
                    Image(systemName: "trash")
                        .foregroundColor(.red)
                        .frame(width: 44, height: 44)
                }
                .buttonStyle(.plain)
                .accessibilityLabel("Delete")
            }
        }
        .frame(minHeight: 48)
        .contentShape(Rectangle())
        .onTapGesture(perform: onClick)
        .accessibilityAddTraits(.isButton)
    }
}
