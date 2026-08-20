import SwiftUI

public enum NativeAppCheckBoxLogic {
    public static func next(isSelected: Bool) -> Bool {
        !isSelected
    }
}

public struct NativeAppCheckBox: View {
    let text: String
    let isSelected: Bool
    let onCheckChange: (Bool) -> Void

    public init(text: String, isSelected: Bool, onCheckChange: @escaping (Bool) -> Void) {
        self.text = text
        self.isSelected = isSelected
        self.onCheckChange = onCheckChange
    }

    public var body: some View {
        Button(action: { onCheckChange(NativeAppCheckBoxLogic.next(isSelected: isSelected)) }) {
            HStack {
                Text(text)
                    .fontWeight(.semibold)
                    .foregroundColor(.primary)
                Spacer()
                Image(systemName: isSelected ? "largecircle.fill.circle" : "circle")
                    .foregroundColor(isSelected ? .accentColor : .secondary)
            }
        }
        .buttonStyle(.plain)
    }
}
