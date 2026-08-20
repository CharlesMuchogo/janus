import XCTest
@testable import JanusUI

final class NativeAppButtonLogicTests: XCTestCase {
    func testInteractiveWhenEnabledAndNotLoading() {
        XCTAssertTrue(NativeAppButtonLogic.isInteractive(enabled: true, loading: false))
    }

    func testNotInteractiveWhenDisabled() {
        XCTAssertFalse(NativeAppButtonLogic.isInteractive(enabled: false, loading: false))
    }

    func testNotInteractiveWhileLoadingEvenIfEnabled() {
        XCTAssertFalse(NativeAppButtonLogic.isInteractive(enabled: true, loading: true))
    }

    func testDisplayTextShowsTextWhenNotLoading() {
        XCTAssertEqual(
            NativeAppButtonLogic.displayText(text: "Submit", loading: false, loadingText: "Submitting...."),
            "Submit"
        )
    }

    func testDisplayTextShowsLoadingTextWhenLoading() {
        XCTAssertEqual(
            NativeAppButtonLogic.displayText(text: "Submit", loading: true, loadingText: "Submitting...."),
            "Submitting...."
        )
    }
}
