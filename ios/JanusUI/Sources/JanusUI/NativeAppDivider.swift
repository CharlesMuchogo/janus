import SwiftUI

public struct NativeAppDivider: View {
    public init() {}

    public var body: some View {
        Rectangle()
            .fill(Color(.separator))
            .frame(maxWidth: .infinity, maxHeight: .infinity)
            .accessibilityHidden(true)
    }
}
