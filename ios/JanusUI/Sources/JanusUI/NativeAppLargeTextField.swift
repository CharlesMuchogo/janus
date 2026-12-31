import SwiftUI

public enum NativeAppLargeTextFieldLogic {
    public static let lineHeight: CGFloat = 22

    public static func minHeight(minLines: Int) -> CGFloat {
        CGFloat(max(minLines, 1)) * lineHeight + 16
    }
}

public struct NativeAppLargeTextField: View {
    let value: String
    let placeholder: String
    let onValueChange: (String) -> Void
    let label: String
    let error: String?
    let required: Bool
    let enabled: Bool
    let minLines: Int
    let counterText: String?
    let counterIsError: Bool

    public init(
        value: String,
        placeholder: String,
        onValueChange: @escaping (String) -> Void,
        label: String,
        error: String?,
        required: Bool,
        enabled: Bool,
        minLines: Int,
        counterText: String?,
        counterIsError: Bool
    ) {
        self.value = value
        self.placeholder = placeholder
        self.onValueChange = onValueChange
        self.label = label
        self.error = error
        self.required = required
        self.enabled = enabled
        self.minLines = minLines
        self.counterText = counterText
        self.counterIsError = counterIsError
    }

    private var binding: Binding<String> {
        Binding(get: { value }, set: onValueChange)
    }

    public var body: some View {
        VStack(alignment: .leading, spacing: 4) {
            if !label.isEmpty {
                HStack(spacing: 2) {
                    Text(label)
                        .font(.subheadline.weight(.semibold))
                    if required {
                        Text("*")
                            .font(.subheadline.weight(.semibold))
                            .foregroundColor(.red)
                    }
                }
            }

            ZStack(alignment: .topLeading) {
                TextEditor(text: binding)
                    .scrollContentBackground(.hidden)
                    .disabled(!enabled)
                    .frame(minHeight: NativeAppLargeTextFieldLogic.minHeight(minLines: minLines))
                if value.isEmpty {
                    Text(placeholder)
                        .foregroundColor(.secondary)
                        .padding(.horizontal, 5)
                        .padding(.vertical, 8)
                        .allowsHitTesting(false)
                }
            }
            .padding(.horizontal, 10)
            .padding(.vertical, 4)
            .background(Color(.secondarySystemBackground))
            .clipShape(RoundedRectangle(cornerRadius: 12))

            if let counterText {
                Text(counterText)
                    .font(.caption)
                    .foregroundColor(counterIsError ? .red : .secondary)
                    .frame(maxWidth: .infinity, alignment: .trailing)
            }

            if let error {
                Text(error)
                    .font(.caption.weight(.medium))
                    .foregroundColor(.red)
            }
        }
    }
}
