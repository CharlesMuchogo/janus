import SwiftUI

public enum NativeAppTitleStyle: String {
    case large
    case section
    case group
    case topBar

    public init(key: String) {
        self = NativeAppTitleStyle(rawValue: key) ?? .section
    }

    var font: Font {
        switch self {
        case .large: return .system(size: 32, weight: .bold)
        case .section: return .headline
        case .group: return .footnote.weight(.semibold)
        case .topBar: return .headline.weight(.medium)
        }
    }

    var minHeight: CGFloat {
        switch self {
        case .large: return 52
        case .section: return 40
        case .group, .topBar: return 0
        }
    }

    var fillsWidth: Bool {
        self != .topBar
    }
}

public struct NativeAppTitle: View {
    let text: String
    let style: NativeAppTitleStyle
    let actionLabel: String?
    let onAction: () -> Void

    public init(text: String, styleKey: String, actionLabel: String?, onAction: @escaping () -> Void) {
        self.text = text
        self.style = NativeAppTitleStyle(key: styleKey)
        self.actionLabel = actionLabel
        self.onAction = onAction
    }

    public var body: some View {
        HStack {
            Text(text)
                .font(style.font)
                .tracking(style == .large ? -0.5 : 0)
                .foregroundColor(style == .group ? .secondary : .primary)
                .accessibilityAddTraits(.isHeader)
            if style.fillsWidth {
                Spacer(minLength: 8)
            }
            if let actionLabel {
                Button(actionLabel, action: onAction)
                    .font(.subheadline.weight(.semibold))
            }
        }
        .frame(minHeight: style.minHeight)
        .padding(.leading, style == .group ? 4 : 0)
        .padding(.bottom, style == .group ? 8 : 0)
    }
}
