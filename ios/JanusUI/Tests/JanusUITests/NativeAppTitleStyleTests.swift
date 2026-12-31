import XCTest
@testable import JanusUI

final class NativeAppTitleStyleTests: XCTestCase {
    func testKotlinStyleKeysMapToStyles() {
        XCTAssertEqual(NativeAppTitleStyle(key: "large"), .large)
        XCTAssertEqual(NativeAppTitleStyle(key: "section"), .section)
        XCTAssertEqual(NativeAppTitleStyle(key: "group"), .group)
        XCTAssertEqual(NativeAppTitleStyle(key: "topBar"), .topBar)
    }

    func testUnknownKeyFallsBackToSection() {
        XCTAssertEqual(NativeAppTitleStyle(key: "huge"), .section)
    }

    func testOnlyTopBarWrapsItsWidth() {
        XCTAssertFalse(NativeAppTitleStyle.topBar.fillsWidth)
        XCTAssertTrue(NativeAppTitleStyle.large.fillsWidth)
        XCTAssertTrue(NativeAppTitleStyle.section.fillsWidth)
        XCTAssertTrue(NativeAppTitleStyle.group.fillsWidth)
    }
}
