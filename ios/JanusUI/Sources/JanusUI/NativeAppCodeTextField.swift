import SwiftUI

public enum NativeAppCodeTextFieldLogic {
    public static func cells(value: String, length: Int) -> [String?] {
        let characters = Array(value)
        return (0..<max(length, 0)).map { index in
            index < characters.count ? String(characters[index]) : nil
        }
    }

    public static func activeIndex(value: String, length: Int) -> Int? {
        value.count < length ? value.count : nil
    }

    public static func cellSide(circular: Bool) -> CGFloat {
        circular ? 40 : 52
    }
}

public struct NativeAppCodeTextField: View {
    let value: String
    let length: Int
    let enabled: Bool
    let readOnly: Bool
    let obscureText: Bool
    let circular: Bool
    let numeric: Bool
    let onValueChange: (String) -> Void

    @FocusState private var focused: Bool

    public init(
        value: String,
        length: Int,
        enabled: Bool,
        readOnly: Bool = false,
        obscureText: Bool,
        circular: Bool,
        numeric: Bool,
        onValueChange: @escaping (String) -> Void
    ) {
        self.value = value
        self.length = length
        self.enabled = enabled
        self.readOnly = readOnly
        self.obscureText = obscureText
        self.circular = circular
        self.numeric = numeric
        self.onValueChange = onValueChange
    }

    private var binding: Binding<String> {
        Binding(get: { value }, set: onValueChange)
    }

    public var body: some View {
        let activeIndex = readOnly ? nil : NativeAppCodeTextFieldLogic.activeIndex(value: value, length: length)
        let side = NativeAppCodeTextFieldLogic.cellSide(circular: circular)

        HStack(spacing: 8) {
            ForEach(Array(NativeAppCodeTextFieldLogic.cells(value: value, length: length).enumerated()), id: \.offset) { index, character in
                let highlighted = character != nil || (focused && index == activeIndex)
                cellShape
                    .stroke(highlighted ? Color.accentColor : Color(.separator), lineWidth: highlighted ? 1.5 : 1)
                    .frame(width: side, height: side)
                    .overlay {
                        if let character {
                            if obscureText {
                                Circle()
                                    .fill(Color.accentColor)
                                    .frame(width: 12, height: 12)
                            } else {
                                Text(character)
                                    .font(.title2.weight(.bold))
                            }
                        }
                    }
            }
        }
        .frame(maxWidth: .infinity)
        .padding(.vertical, 4)
        .background(alignment: .center) {
            if !readOnly {
                TextField("", text: binding)
                    .keyboardType(numeric ? .numberPad : .default)
                    .textContentType(obscureText ? nil : .oneTimeCode)
                    .textInputAutocapitalization(.never)
                    .autocorrectionDisabled(true)
                    .focused($focused)
                    .disabled(!enabled)
                    .frame(width: 1, height: 1)
                    .opacity(0.01)
                    .accessibilityHidden(true)
            }
        }
        .contentShape(Rectangle())
        .onTapGesture { if enabled && !readOnly { focused = true } }
        .accessibilityElement(children: .ignore)
        .accessibilityLabel("Code, \(value.count) of \(length) entered")
        .opacity(enabled || readOnly ? 1 : 0.5)
    }

    private var cellShape: AnyShape {
        circular ? AnyShape(Circle()) : AnyShape(RoundedRectangle(cornerRadius: 12))
    }
}
