import SwiftUI

public struct NativeAppFilterChip: View {
    let text: String
    let isSelected: Bool
    let onClick: () -> Void

    public init(text: String, isSelected: Bool, onClick: @escaping () -> Void) {
        self.text = text
        self.isSelected = isSelected
        self.onClick = onClick
    }

    public var body: some View {
        Button(action: onClick) {
            Text(text)
                .font(.subheadline.weight(.semibold))
                .foregroundColor(isSelected ? .primary : .secondary)
                .padding(.horizontal, 16)
                .padding(.vertical, 8)
                .background(Capsule().fill(isSelected ? Color.accentColor.opacity(0.15) : Color(.secondarySystemBackground)))
                .overlay(Capsule().stroke(isSelected ? Color.accentColor : Color(.separator), lineWidth: 2))
        }
        .buttonStyle(.plain)
        .accessibilityAddTraits(isSelected ? .isSelected : [])
        .fixedSize()
    }
}
