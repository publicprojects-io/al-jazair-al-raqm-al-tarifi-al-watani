import Foundation
import XCTest
import PublicProjectsAlJazairAlRaqmAlTarifiAlWatani

final class AlJazairAlRaqmAlTarifiAlWataniTests: XCTestCase {
    /// Every worked example in spec/index.md, with its documented result (nil when valid).
    let worked: [(String, ErrorKind?)] = [
        ("109001601234560012", nil),
        ("10900160123456001", .length),
        ("§09001601234560012", .characters),
    ]

    /// Asserts the result of `validate` for one value; nil means valid.
    func expect(_ value: String, _ want: ErrorKind?, file: StaticString = #filePath, line: UInt = #line) {
        XCTAssertEqual(AlJazairAlRaqmAlTarifiAlWatani.validate(value), want, "validate(\(value.debugDescription))", file: file, line: line)
    }

    /// Asserts that two strings have the same UTF-8 bytes (String == would allow canonical
    /// equivalents).
    func sameBytes(_ a: String, _ b: String, file: StaticString = #filePath, line: UInt = #line) {
        XCTAssertEqual(Array(a.utf8), Array(b.utf8), "\(a.debugDescription) != \(b.debugDescription)", file: file, line: line)
    }

    func testExampleIsValidAndEveryConstructorAgrees() throws {
        expect("109001601234560012", nil)
        XCTAssertTrue(AlJazairAlRaqmAlTarifiAlWatani.isValid("109001601234560012"))
        let id = try AlJazairAlRaqmAlTarifiAlWatani.parse("109001601234560012")
        sameBytes(id.value, AlJazairAlRaqmAlTarifiAlWatani.compact("109001601234560012"))
        sameBytes(id.value, "109001601234560012")
        sameBytes(id.description, id.value)
        XCTAssertEqual(AlJazairAlRaqmAlTarifiAlWatani("109001601234560012"), id)
        XCTAssertEqual(AlJazairAlRaqmAlTarifiAlWatani(id.description), id)
        XCTAssertEqual(try AlJazairAlRaqmAlTarifiAlWatani.parse(AlJazairAlRaqmAlTarifiAlWatani.compact("109001601234560012")), id, "two spellings of one identifier differ")
        XCTAssertEqual(Set([id, try AlJazairAlRaqmAlTarifiAlWatani.parse(AlJazairAlRaqmAlTarifiAlWatani.compact("109001601234560012"))]).count, 1)
        XCTAssertFalse(id < id)
        let data = try JSONEncoder().encode([id])
        let encoder = JSONEncoder()
        encoder.outputFormatting = .withoutEscapingSlashes
        XCTAssertEqual(String(decoding: try encoder.encode([id]), as: UTF8.self), "[\"109001601234560012\"]")
        XCTAssertEqual(try JSONDecoder().decode([AlJazairAlRaqmAlTarifiAlWatani].self, from: data), [id])
        XCTAssertThrowsError(try JSONDecoder().decode([AlJazairAlRaqmAlTarifiAlWatani].self, from: Data("[\"§09001601234560012\"]".utf8)))
    }

    func testWorkedExamples() {
        for (value, want) in worked {
            expect(value, want)
            XCTAssertEqual(AlJazairAlRaqmAlTarifiAlWatani.isValid(value), want == nil, "isValid(\(value.debugDescription)) disagrees with validate")
            XCTAssertEqual(AlJazairAlRaqmAlTarifiAlWatani(value) == nil, want != nil)
            do {
                let id = try AlJazairAlRaqmAlTarifiAlWatani.parse(value)
                XCTAssertNil(want, "parse(\(value.debugDescription)) accepted")
                sameBytes(id.value, AlJazairAlRaqmAlTarifiAlWatani.compact(value))
            } catch {
                XCTAssertEqual(error as? ErrorKind, want, "parse(\(value.debugDescription)) threw \(error)")
            }
        }
    }

    func testCompactIsIdempotent() {
        for (value, want) in worked {
            let once = AlJazairAlRaqmAlTarifiAlWatani.compact(value)
            sameBytes(AlJazairAlRaqmAlTarifiAlWatani.compact(once), once)
            expect(once, want)
        }
    }

    func testValidationIsTotal() {
        let scalars = Array("109001601234560012".unicodeScalars)
        let replacements: [Unicode.Scalar] = ["é", "€", "𝟘", "\u{0}", "a", "Z", "-", " ", "\u{301}"]
        for i in scalars.indices {
            for r in replacements {
                var copied = scalars
                copied[i] = r
                let value = String(String.UnicodeScalarView(copied))
                _ = AlJazairAlRaqmAlTarifiAlWatani.validate(value)
                _ = AlJazairAlRaqmAlTarifiAlWatani.compact(value)
                _ = AlJazairAlRaqmAlTarifiAlWatani(value)
            }
        }
        for i in 0..<max(scalars.count - 1, 0) {
            for r in ["é", "ß", "Ñ", "𝟘", "e\u{301}", "🇬🇧"] {
                let value = String(String.UnicodeScalarView(scalars[..<i])) + r + String(String.UnicodeScalarView(scalars[(i + 2)...]))
                _ = AlJazairAlRaqmAlTarifiAlWatani.validate(value)
            }
        }
        for n in 0..<40 {
            for c in ["0", "9", "A", "é", "€", "§"] {
                _ = AlJazairAlRaqmAlTarifiAlWatani.validate(String(repeating: c, count: n))
            }
        }
        // Swift strings are always valid Unicode; decoding invalid UTF-8 gives U+FFFD.
        _ = AlJazairAlRaqmAlTarifiAlWatani.validate(String(decoding: [0xFF, 0xFE], as: UTF8.self))
    }

    func testErrorsNameTheRuleAndNeverEchoTheInput() {
        let error = AlJazairAlRaqmAlTarifiAlWatani.validate("§09001601234560012")
        XCTAssertEqual(error, .characters)
        XCTAssertEqual(error?.description, "characters that cannot appear in this identifier")
        XCTAssertFalse(String(describing: error).contains("§"))
        XCTAssertEqual(ErrorKind.checksum.description, "the check digit or check letter does not match")
        XCTAssertEqual(ErrorKind.allCases.map(\.rawValue), ["Characters", "Length", "Checksum", "Date", "Structure"])
    }

    // Scheme-specific cases, ported from the Rust crate's tests.

    func testCoversWorkedCases() {
        expect("10900160123456001", .length)
    }
}
