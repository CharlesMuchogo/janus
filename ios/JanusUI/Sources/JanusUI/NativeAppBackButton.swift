import SwiftUI

public struct NativeAppBackButton: View {
    let contentDescription: String
    let onClick: () -> Void

    public init(contentDescription: String, onClick: @escaping () -> Void) {
        self.contentDescription = contentDescription
        self.onClick = onClick
    }

    public var body: some View {
        Button(action: onClick) {
            Image(systemName: "chevron.backward")
                .font(.system(size: 20, weight: .semibold))
                .frame(maxWidth: .infinity, maxHeight: .infinity)
                .contentShape(Rectangle())
        }
        .foregroundColor(.primary)
        .accessibilityLabel(contentDescription)
    }
}
