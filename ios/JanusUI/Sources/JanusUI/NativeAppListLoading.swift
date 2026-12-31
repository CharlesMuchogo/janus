import SwiftUI

public struct NativeAppListLoading: View {
    let rows: Int
    @State private var dimmed = false

    public init(rows: Int) {
        self.rows = rows
    }

    public var body: some View {
        VStack(spacing: 8) {
            ForEach(0..<max(rows, 0), id: \.self) { _ in
                HStack(alignment: .top, spacing: 16) {
                    Circle()
                        .frame(width: 48, height: 48)
                    VStack(alignment: .leading, spacing: 12) {
                        RoundedRectangle(cornerRadius: 6)
                            .frame(height: 20)
                        RoundedRectangle(cornerRadius: 6)
                            .frame(width: 120, height: 16)
                    }
                }
                .padding(.vertical, 4)
            }
        }
        .foregroundColor(Color(.systemFill))
        .opacity(dimmed ? 0.4 : 1)
        .accessibilityLabel("Loading")
        .onAppear {
            withAnimation(.easeInOut(duration: 0.8).repeatForever(autoreverses: true)) {
                dimmed = true
            }
        }
    }
}
