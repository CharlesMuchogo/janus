import SwiftUI
import UIKit

/// Wraps SwiftUI views in hosting controllers so app-side renderer glue stays a one-liner per method.
public enum NativeHost {
    public static func make<Content: View>(_ view: Content) -> UIViewController {
        let hosting = UIHostingController(rootView: view)
        hosting.view.backgroundColor = .clear
        hosting.sizingOptions = .intrinsicContentSize
        return hosting
    }

    public static func update<Content: View>(_ viewController: UIViewController, _ view: Content) {
        (viewController as? UIHostingController<Content>)?.rootView = view
    }
}

extension UIApplication {
    static var janusKeyWindow: UIWindow? {
        shared.connectedScenes
            .compactMap { $0 as? UIWindowScene }
            .flatMap(\.windows)
            .first { $0.isKeyWindow }
    }

    static var janusTopViewController: UIViewController? {
        var top = janusKeyWindow?.rootViewController
        while let presented = top?.presentedViewController {
            top = presented
        }
        return top
    }
}
