// ==== al-jazair-al-raqm-al-tarifi-al-watani
private func validateCompact(_ s: [UInt8]) -> ErrorKind? {
    // Format only: eighteen digits. The control key is not checked because its algorithm is
    // not published.
    checkDigits(s, 18)
}
// TESTS
func testCoversWorkedCases() {
    expect("10900160123456001", .length)
}
