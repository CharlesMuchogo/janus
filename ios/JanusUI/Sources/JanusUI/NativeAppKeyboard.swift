import SwiftUI

public enum NativeAppKeyboardLogic {
    public static let deleteKey = "delete"
    public static let blankKey = ""
    public static let keys = ["1", "2", "3", "4", "5", "6", "7", "8", "9", blankKey, "0", deleteKey]

    public static func isTappable(_ key: String, enabled: Bool) -> Bool {
        enabled && key != blankKey
    }
}

public struct NativeAppKeyboard: View {
    let enabled: Bool
    let onKey: (String) -> Void
    let onDelete: () -> Void

    public init(enabled: Bool, onKey: @escaping (String) -> Void, onDelete: @escaping () -> Void) {
        self.enabled = enabled
        self.onKey = onKey
        self.onDelete = onDelete
    }

    private let columns = Array(repeating: GridItem(.flexible(), spacing: 12), count: 3)

    public var body: some View {
        LazyVGrid(columns: columns, spacing: 12) {
            ForEach(NativeAppKeyboardLogic.keys, id: \.self) { key in
                Button {
                    if key == NativeAppKeyboardLogic.deleteKey { onDelete() } else { onKey(key) }
                } label: {
                    Group {
                        if key == NativeAppKeyboardLogic.deleteKey {
                            Image(systemName: "delete.left")
                                .font(.title2)
                        } else {
                            Text(key)
                                .font(.title.weight(.medium))
                        }
                    }
                    .frame(maxWidth: .infinity, minHeight: 56)
                    .contentShape(Rectangle())
                }
                .buttonStyle(.plain)
                .disabled(!NativeAppKeyboardLogic.isTappable(key, enabled: enabled))
                .accessibilityLabel(key == NativeAppKeyboardLogic.deleteKey ? "Delete" : key)
                .accessibilityHidden(key == NativeAppKeyboardLogic.blankKey)
            }
        }
        .padding(12)
        .opacity(enabled ? 1 : 0.5)
    }
}
