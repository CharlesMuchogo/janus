import SwiftUI

public struct NativeAppCircularProgressIndicator: View {
    public init() {}

    public var body: some View {
        ProgressView()
            .progressViewStyle(.circular)
            .tint(.accentColor)
            .frame(maxWidth: .infinity, maxHeight: .infinity)
    }
}
