import XCTest
@testable import JanusUI

final class NativeAppCodeTextFieldLogicTests: XCTestCase {
    func testCellsArePaddedToLength() {
        XCTAssertEqual(NativeAppCodeTextFieldLogic.cells(value: "12", length: 4), ["1", "2", nil, nil])
    }

    func testEmptyValueGivesEmptyCells() {
        XCTAssertEqual(NativeAppCodeTextFieldLogic.cells(value: "", length: 3), [nil, nil, nil])
    }

    func testActiveIndexIsNextEmptyCell() {
        XCTAssertEqual(NativeAppCodeTextFieldLogic.activeIndex(value: "12", length: 4), 2)
    }

    func testNoActiveIndexWhenFull() {
        XCTAssertNil(NativeAppCodeTextFieldLogic.activeIndex(value: "1234", length: 4))
    }

    func testCircularCellsAreSmaller() {
        XCTAssertLessThan(
            NativeAppCodeTextFieldLogic.cellSide(circular: true),
            NativeAppCodeTextFieldLogic.cellSide(circular: false)
        )
    }
}
