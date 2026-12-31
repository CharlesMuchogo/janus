import SwiftUI

public struct NativeAppStatusBadge: View {
    let text: String
    let tone: NativeTone
    let iconName: String?

    public init(text: String, toneKey: String, iconName: String?) {
        self.text = text
        self.tone = NativeTone(key: toneKey)
        self.iconName = iconName
    }

    public var body: some View {
        HStack(spacing: 3) {
            if let iconName {
                Image(systemName: iconName)
                    .font(.system(size: 10, weight: .semibold))
            }
            Text(text)
                .font(.caption2.weight(.semibold))
        }
        .foregroundColor(tone.foreground)
        .padding(.horizontal, 8)
        .padding(.vertical, 3)
        .background(Capsule().fill(tone.background))
        .fixedSize()
    }
}
