import SwiftUI

public struct NativeAppIconTile: View {
    let iconName: String
    let tone: NativeTone
    let circular: Bool
    let contentDescription: String?

    public init(iconName: String, toneKey: String, circular: Bool = false, contentDescription: String?) {
        self.iconName = iconName
        self.tone = NativeTone(key: toneKey)
        self.circular = circular
        self.contentDescription = contentDescription
    }

    public var body: some View {
        GeometryReader { geometry in
            let side = min(geometry.size.width, geometry.size.height)
            RoundedRectangle(cornerRadius: circular ? side / 2 : side * 0.3)
                .fill(tone.background)
                .overlay(
                    Image(systemName: iconName)
                        .resizable()
                        .scaledToFit()
                        .frame(width: side * 0.5, height: side * 0.5)
                        .foregroundColor(tone.foreground)
                )
                .frame(width: side, height: side)
        }
        .accessibilityElement(children: .ignore)
        .accessibilityLabel(contentDescription ?? "")
        .accessibilityHidden(contentDescription == nil)
    }
}
