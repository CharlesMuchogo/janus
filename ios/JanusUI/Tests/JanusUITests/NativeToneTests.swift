import XCTest
@testable import JanusUI

final class NativeToneTests: XCTestCase {
    func testKnownKeysMapToTones() {
        XCTAssertEqual(NativeTone(key: "accent"), .accent)
        XCTAssertEqual(NativeTone(key: "success"), .success)
        XCTAssertEqual(NativeTone(key: "warning"), .warning)
        XCTAssertEqual(NativeTone(key: "critical"), .critical)
        XCTAssertEqual(NativeTone(key: "neutral"), .neutral)
    }

    func testUnknownKeyFallsBackToAccent() {
        XCTAssertEqual(NativeTone(key: "unknown"), .accent)
    }
}
