import SwiftUI

public enum NativeAppTextFieldIcon: String {
    case email
    case lock
    case person
    case wallet
    case badge
    case arrowDropDown

    var systemName: String {
        switch self {
        case .email: return "envelope"
        case .lock: return "lock"
        case .person: return "person"
        case .wallet: return "wallet.pass"
        case .badge: return "person.text.rectangle"
        case .arrowDropDown: return "chevron.down"
        }
    }
}

/// Pure mapping logic, testable without rendering SwiftUI.
public enum NativeAppTextFieldLogic {
    public static func keyboardType(for key: String) -> UIKeyboardType {
        switch key {
        case "email": return .emailAddress
        case "phone": return .phonePad
        case "number", "numberPassword": return .numberPad
        case "decimal": return .decimalPad
        default: return .default
        }
    }

    public static func isSecure(keyboardTypeKey: String) -> Bool {
        keyboardTypeKey == "password" || keyboardTypeKey == "numberPassword"
    }

    public static func isCredential(keyboardTypeKey: String) -> Bool {
        keyboardTypeKey == "email" || isSecure(keyboardTypeKey: keyboardTypeKey)
    }

    public static func textContentType(for key: String) -> UITextContentType? {
        switch key {
        case "email": return .emailAddress
        case "password", "numberPassword": return .password
        case "phone": return .telephoneNumber
        default: return nil
        }
    }
}

public struct NativeAppTextField: View {
    let label: String
    let value: String
    let placeholder: String
    let error: String?
    let onValueChanged: (String) -> Void
    let keyboardTypeKey: String
    let passwordVisible: Bool
    let onTogglePasswordVisibility: (() -> Void)?
    let enabled: Bool
    let required: Bool
    let leadingIcon: NativeAppTextFieldIcon?
    let trailingIcon: NativeAppTextFieldIcon?

    public init(
        label: String,
        value: String,
        placeholder: String,
        error: String?,
        onValueChanged: @escaping (String) -> Void,
        keyboardTypeKey: String,
        passwordVisible: Bool,
        onTogglePasswordVisibility: (() -> Void)?,
        enabled: Bool,
        required: Bool,
        leadingIcon: NativeAppTextFieldIcon?,
        trailingIcon: NativeAppTextFieldIcon?
    ) {
        self.label = label
        self.value = value
        self.placeholder = placeholder
        self.error = error
        self.onValueChanged = onValueChanged
        self.keyboardTypeKey = keyboardTypeKey
        self.passwordVisible = passwordVisible
        self.onTogglePasswordVisibility = onTogglePasswordVisibility
        self.enabled = enabled
        self.required = required
        self.leadingIcon = leadingIcon
        self.trailingIcon = trailingIcon
    }

    private var binding: Binding<String> {
        Binding(get: { value }, set: onValueChanged)
    }

    private var isSecure: Bool {
        NativeAppTextFieldLogic.isSecure(keyboardTypeKey: keyboardTypeKey)
    }

    private var isCredential: Bool {
        NativeAppTextFieldLogic.isCredential(keyboardTypeKey: keyboardTypeKey)
    }

    public var body: some View {
        VStack(alignment: .leading, spacing: 4) {
            if !label.isEmpty {
                HStack(spacing: 0) {
                    Text(label).font(.subheadline.weight(.semibold))
                    if required {
                        Text(" *").font(.subheadline.weight(.semibold)).foregroundColor(.red)
                    }
                }
            }

            HStack {
                if let leadingIcon {
                    Image(systemName: leadingIcon.systemName)
                        .foregroundColor(.secondary)
                }

                Group {
                    if isSecure && !passwordVisible {
                        SecureField(placeholder, text: binding)
                    } else {
                        TextField(placeholder, text: binding)
                    }
                }
                .keyboardType(NativeAppTextFieldLogic.keyboardType(for: keyboardTypeKey))
                .textContentType(NativeAppTextFieldLogic.textContentType(for: keyboardTypeKey))
                .textInputAutocapitalization(isCredential ? .never : nil)
                .autocorrectionDisabled(isCredential)
                .disabled(!enabled)

                if let onTogglePasswordVisibility {
                    Button(action: onTogglePasswordVisibility) {
                        Image(systemName: passwordVisible ? "eye.slash" : "eye")
                            .foregroundColor(.secondary)
                    }
                } else if let trailingIcon {
                    Image(systemName: trailingIcon.systemName)
                        .foregroundColor(.secondary)
                }
            }
            .padding(12)
            .background(Color(.secondarySystemBackground))
            .clipShape(RoundedRectangle(cornerRadius: 10))

            if let error {
                Text(error)
                    .font(.caption)
                    .foregroundColor(.red)
            }
        }
    }
}
