import XCTest
@testable import JanusUI

final class NativeAppCheckBoxLogicTests: XCTestCase {
    func testTogglingSelectedFlipsToUnselected() {
        XCTAssertFalse(NativeAppCheckBoxLogic.next(isSelected: true))
    }

    func testTogglingUnselectedFlipsToSelected() {
        XCTAssertTrue(NativeAppCheckBoxLogic.next(isSelected: false))
    }
}
