import SwiftUI

public enum NativeAppButtonStyle {
    case primary
    case secondary
    case destructive
}

/// Pure decision logic pulled out of the view so it's testable without rendering SwiftUI.
public enum NativeAppButtonLogic {
    public static func isInteractive(enabled: Bool, loading: Bool) -> Bool {
        enabled && !loading
    }

    public static func displayText(text: String, loading: Bool, loadingText: String) -> String {
        loading ? loadingText : text
    }
}

public struct NativeAppButton: View {
    let text: String
    let enabled: Bool
    let loading: Bool
    let loadingText: String
    let style: NativeAppButtonStyle
    let onClick: () -> Void

    public init(
        text: String,
        enabled: Bool,
        loading: Bool,
        loadingText: String,
        style: NativeAppButtonStyle,
        onClick: @escaping () -> Void
    ) {
        self.text = text
        self.enabled = enabled
        self.loading = loading
        self.loadingText = loadingText
        self.style = style
        self.onClick = onClick
    }

    public var body: some View {
        Button(action: onClick) {
            HStack(spacing: 8) {
                if loading {
                    ProgressView()
                        .tint(foregroundColor)
                }
                Text(NativeAppButtonLogic.displayText(text: text, loading: loading, loadingText: loadingText))
                    .fontWeight(.semibold)
            }
            .frame(maxWidth: .infinity, minHeight: 54)
        }
        .foregroundColor(foregroundColor)
        .background(backgroundColor)
        .clipShape(RoundedRectangle(cornerRadius: 14))
        .disabled(!NativeAppButtonLogic.isInteractive(enabled: enabled, loading: loading))
        .opacity(enabled ? 1 : 0.5)
    }

    private var backgroundColor: Color {
        switch style {
        case .primary: return .accentColor
        case .secondary: return Color(.secondarySystemBackground)
        case .destructive: return .clear
        }
    }

    private var foregroundColor: Color {
        switch style {
        case .primary: return .white
        case .secondary: return .primary
        case .destructive: return .red
        }
    }
}
