// ==== al-jazair-al-raqm-al-tarifi-al-watani
function validateCompact(s: string): ErrorKind | null {
    // Format only: eighteen digits. The control key is not checked because its algorithm is
    // not published.
    return checkDigits(s, [18]);
}
// TESTS
test("covers worked cases", () => {
    expect(validate("10900160123456001")).toEqual({ valid: false, error: "Length" });
});
