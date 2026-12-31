import SwiftUI

public enum NativeAppDropDownLogic {
    public static func displayText(selectedText: String, placeholder: String) -> String {
        selectedText.isEmpty ? placeholder : selectedText
    }

    public static func showsPlaceholderStyle(selectedText: String, hasSelection: Bool) -> Bool {
        selectedText.isEmpty || !hasSelection
    }
}

public struct NativeAppDropDown: View {
    let label: String
    let optionLabels: [String]
    let selectedText: String
    let hasSelection: Bool
    let error: String?
    let placeholder: String
    let onOptionSelected: (Int) -> Void

    public init(
        label: String,
        optionLabels: [String],
        selectedText: String,
        hasSelection: Bool,
        error: String?,
        placeholder: String,
        onOptionSelected: @escaping (Int) -> Void
    ) {
        self.label = label
        self.optionLabels = optionLabels
        self.selectedText = selectedText
        self.hasSelection = hasSelection
        self.error = error
        self.placeholder = placeholder
        self.onOptionSelected = onOptionSelected
    }

    public var body: some View {
        VStack(alignment: .leading, spacing: 4) {
            if !label.isEmpty {
                Text(label)
                    .font(.subheadline.weight(.semibold))
            }

            Menu {
                ForEach(Array(optionLabels.enumerated()), id: \.offset) { index, option in
                    Button(option) { onOptionSelected(index) }
                }
            } label: {
                HStack {
                    Text(NativeAppDropDownLogic.displayText(selectedText: selectedText, placeholder: placeholder))
                        .foregroundColor(
                            NativeAppDropDownLogic.showsPlaceholderStyle(selectedText: selectedText, hasSelection: hasSelection)
                                ? .secondary
                                : .primary
                        )
                        .lineLimit(1)
                    Spacer()
                    Image(systemName: "chevron.up.chevron.down")
                        .font(.footnote)
                        .foregroundColor(.secondary)
                }
                .padding(.horizontal, 14)
                .frame(minHeight: 52)
                .background(Color(.secondarySystemBackground))
                .clipShape(RoundedRectangle(cornerRadius: 10))
            }

            if let error, !error.isEmpty {
                Text(error)
                    .font(.caption.weight(.medium))
                    .foregroundColor(.red)
                    .frame(maxWidth: .infinity, alignment: .trailing)
            }
        }
    }
}
