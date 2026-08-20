import XCTest
@testable import JanusUI

final class NativeAppAlertDialogLogicTests: XCTestCase {
    func testConfirmRunsOnConfirmBeforeOnDismiss() {
        var calls: [String] = []
        NativeAppAlertDialogLogic.handleConfirm(
            onConfirm: { calls.append("confirm") },
            onDismiss: { calls.append("dismiss") }
        )
        XCTAssertEqual(calls, ["confirm", "dismiss"])
    }

    func testConfirmWithoutOnConfirmStillDismisses() {
        var dismissed = false
        NativeAppAlertDialogLogic.handleConfirm(onConfirm: nil, onDismiss: { dismissed = true })
        XCTAssertTrue(dismissed)
    }
}
