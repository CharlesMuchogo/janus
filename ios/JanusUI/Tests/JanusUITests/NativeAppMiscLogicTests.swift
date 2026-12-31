import XCTest
@testable import JanusUI

final class NativeAppMiscLogicTests: XCTestCase {
    func testProgressIsClampedToUnitRange() {
        XCTAssertEqual(NativeAppProgressCircleLogic.clamped(-0.5), 0)
        XCTAssertEqual(NativeAppProgressCircleLogic.clamped(0.42), 0.42)
        XCTAssertEqual(NativeAppProgressCircleLogic.clamped(1.5), 1)
    }

    func testDropDownShowsPlaceholderWhenNothingSelected() {
        XCTAssertEqual(NativeAppDropDownLogic.displayText(selectedText: "", placeholder: "Pick one"), "Pick one")
        XCTAssertTrue(NativeAppDropDownLogic.showsPlaceholderStyle(selectedText: "", hasSelection: false))
    }

    func testDropDownShowsSelection() {
        XCTAssertEqual(NativeAppDropDownLogic.displayText(selectedText: "Kenya", placeholder: "Pick one"), "Kenya")
        XCTAssertFalse(NativeAppDropDownLogic.showsPlaceholderStyle(selectedText: "Kenya", hasSelection: true))
    }

    func testActionSheetDestructiveLookupIsBoundsSafe() {
        XCTAssertTrue(NativeActionSheetLogic.isDestructive(index: 1, destructiveActions: [false, true]))
        XCTAssertFalse(NativeActionSheetLogic.isDestructive(index: 0, destructiveActions: [false, true]))
        XCTAssertFalse(NativeActionSheetLogic.isDestructive(index: 5, destructiveActions: [false, true]))
    }

    func testLargeTextFieldHeightGrowsWithMinLines() {
        XCTAssertGreaterThan(
            NativeAppLargeTextFieldLogic.minHeight(minLines: 6),
            NativeAppLargeTextFieldLogic.minHeight(minLines: 2)
        )
        XCTAssertEqual(
            NativeAppLargeTextFieldLogic.minHeight(minLines: 0),
            NativeAppLargeTextFieldLogic.minHeight(minLines: 1)
        )
    }
}
