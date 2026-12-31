import SwiftUI

public enum NativeAppProgressCircleLogic {
    public static func clamped(_ progress: Double) -> Double {
        min(max(progress, 0), 1)
    }
}

public struct NativeAppProgressCircle: View {
    let label: String
    let progress: Double
    let lineWidth: CGFloat
    let onClick: (() -> Void)?

    public init(label: String, progress: Double, lineWidth: Double, onClick: (() -> Void)?) {
        self.label = label
        self.progress = NativeAppProgressCircleLogic.clamped(progress)
        self.lineWidth = CGFloat(lineWidth)
        self.onClick = onClick
    }

    public var body: some View {
        ZStack {
            Circle()
                .stroke(Color(.systemFill), lineWidth: lineWidth)
            Circle()
                .trim(from: 0, to: progress)
                .stroke(Color.accentColor, style: StrokeStyle(lineWidth: lineWidth, lineCap: .round))
                .rotationEffect(.degrees(-90))
                .animation(.easeOut(duration: 0.8), value: progress)
            Text(label)
                .font(.caption.weight(.semibold))
                .multilineTextAlignment(.center)
                .padding(lineWidth)
        }
        .padding(lineWidth / 2)
        .contentShape(Circle())
        .onTapGesture { onClick?() }
        .accessibilityElement(children: .ignore)
        .accessibilityLabel(label)
        .accessibilityValue("\(Int((progress * 100).rounded())) percent")
    }
}
