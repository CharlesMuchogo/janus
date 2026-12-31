import XCTest
@testable import JanusUI

final class NativeAppTextFieldLogicTests: XCTestCase {
    func testKeyboardTypeMapping() {
        XCTAssertEqual(NativeAppTextFieldLogic.keyboardType(for: "email"), .emailAddress)
        XCTAssertEqual(NativeAppTextFieldLogic.keyboardType(for: "phone"), .phonePad)
        XCTAssertEqual(NativeAppTextFieldLogic.keyboardType(for: "number"), .numberPad)
        XCTAssertEqual(NativeAppTextFieldLogic.keyboardType(for: "numberPassword"), .numberPad)
        XCTAssertEqual(NativeAppTextFieldLogic.keyboardType(for: "decimal"), .decimalPad)
        XCTAssertEqual(NativeAppTextFieldLogic.keyboardType(for: "text"), .default)
        XCTAssertEqual(NativeAppTextFieldLogic.keyboardType(for: "unknown-key"), .default)
    }

    func testIsSecureForPasswordKeyboardTypes() {
        XCTAssertTrue(NativeAppTextFieldLogic.isSecure(keyboardTypeKey: "password"))
        XCTAssertTrue(NativeAppTextFieldLogic.isSecure(keyboardTypeKey: "numberPassword"))
    }

    func testIsNotSecureForOtherKeyboardTypes() {
        XCTAssertFalse(NativeAppTextFieldLogic.isSecure(keyboardTypeKey: "text"))
        XCTAssertFalse(NativeAppTextFieldLogic.isSecure(keyboardTypeKey: "email"))
        XCTAssertFalse(NativeAppTextFieldLogic.isSecure(keyboardTypeKey: "number"))
    }

    func testEmailAndPasswordFieldsAreCredentials() {
        XCTAssertTrue(NativeAppTextFieldLogic.isCredential(keyboardTypeKey: "email"))
        XCTAssertTrue(NativeAppTextFieldLogic.isCredential(keyboardTypeKey: "password"))
        XCTAssertTrue(NativeAppTextFieldLogic.isCredential(keyboardTypeKey: "numberPassword"))
    }

    func testOtherFieldsAreNotCredentials() {
        XCTAssertFalse(NativeAppTextFieldLogic.isCredential(keyboardTypeKey: "text"))
        XCTAssertFalse(NativeAppTextFieldLogic.isCredential(keyboardTypeKey: "phone"))
        XCTAssertFalse(NativeAppTextFieldLogic.isCredential(keyboardTypeKey: "number"))
    }

    func testTextContentTypeEnablesAutoFill() {
        XCTAssertEqual(NativeAppTextFieldLogic.textContentType(for: "email"), .emailAddress)
        XCTAssertEqual(NativeAppTextFieldLogic.textContentType(for: "password"), .password)
        XCTAssertEqual(NativeAppTextFieldLogic.textContentType(for: "numberPassword"), .password)
        XCTAssertEqual(NativeAppTextFieldLogic.textContentType(for: "phone"), .telephoneNumber)
        XCTAssertNil(NativeAppTextFieldLogic.textContentType(for: "text"))
    }

    func testIconSystemNames() {
        XCTAssertEqual(NativeAppTextFieldIcon.email.systemName, "envelope")
        XCTAssertEqual(NativeAppTextFieldIcon.lock.systemName, "lock")
        XCTAssertEqual(NativeAppTextFieldIcon.person.systemName, "person")
        XCTAssertEqual(NativeAppTextFieldIcon.wallet.systemName, "wallet.pass")
        XCTAssertEqual(NativeAppTextFieldIcon.badge.systemName, "person.text.rectangle")
        XCTAssertEqual(NativeAppTextFieldIcon.arrowDropDown.systemName, "chevron.down")
    }
}
