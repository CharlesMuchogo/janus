import SwiftUI

public struct NativeAppSearchBar: View {
    let placeHolder: String
    let query: String
    let onSearch: (String) -> Void

    public init(placeHolder: String, query: String, onSearch: @escaping (String) -> Void) {
        self.placeHolder = placeHolder
        self.query = query
        self.onSearch = onSearch
    }

    private var binding: Binding<String> {
        Binding(get: { query }, set: onSearch)
    }

    public var body: some View {
        HStack {
            Image(systemName: "magnifyingglass")
                .foregroundColor(.secondary)

            TextField(placeHolder, text: binding)

            if !query.isEmpty {
                Button(action: { onSearch("") }) {
                    Image(systemName: "xmark.circle.fill")
                        .foregroundColor(.secondary)
                }
            }
        }
        .padding(10)
        .background(Color(.secondarySystemBackground))
        .clipShape(Capsule())
    }
}
