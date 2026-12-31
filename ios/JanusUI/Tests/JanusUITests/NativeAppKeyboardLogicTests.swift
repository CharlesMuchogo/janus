import XCTest
@testable import JanusUI

final class NativeAppKeyboardLogicTests: XCTestCase {
    func testKeypadHasPhoneLayout() {
        XCTAssertEqual(NativeAppKeyboardLogic.keys, ["1", "2", "3", "4", "5", "6", "7", "8", "9", "", "0", "delete"])
    }

    func testBlankKeyIsNeverTappable() {
        XCTAssertFalse(NativeAppKeyboardLogic.isTappable("", enabled: true))
    }

    func testDigitAndDeleteKeysFollowEnabledState() {
        XCTAssertTrue(NativeAppKeyboardLogic.isTappable("5", enabled: true))
        XCTAssertTrue(NativeAppKeyboardLogic.isTappable("delete", enabled: true))
        XCTAssertFalse(NativeAppKeyboardLogic.isTappable("5", enabled: false))
        XCTAssertFalse(NativeAppKeyboardLogic.isTappable("delete", enabled: false))
    }
}
