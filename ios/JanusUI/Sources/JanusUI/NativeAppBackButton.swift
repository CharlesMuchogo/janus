import SwiftUI

public struct NativeAppBackButton: View {
    let contentDescription: String
    let inverted: Bool
    let onClick: () -> Void

    public init(contentDescription: String, inverted: Bool = false, onClick: @escaping () -> Void) {
        self.contentDescription = contentDescription
        self.inverted = inverted
        self.onClick = onClick
    }

    public var body: some View {
        Button(action: onClick) {
            Image(systemName: "chevron.backward")
                .font(.system(size: 20, weight: .semibold))
                .frame(maxWidth: .infinity, maxHeight: .infinity)
                .contentShape(Rectangle())
        }
        .foregroundColor(inverted ? .white : .primary)
        .accessibilityLabel(contentDescription)
    }
}
