import SwiftUI

public enum NativeTone: String {
    case accent
    case success
    case warning
    case critical
    case neutral

    public init(key: String) {
        self = NativeTone(rawValue: key) ?? .accent
    }

    public var foreground: Color {
        switch self {
        case .accent: return .accentColor
        case .success: return .green
        case .warning: return .orange
        case .critical: return .red
        case .neutral: return .secondary
        }
    }

    public var background: Color {
        switch self {
        case .neutral: return Color(.tertiarySystemFill)
        default: return foreground.opacity(0.14)
        }
    }
}
