// ==== al-jazair-al-raqm-al-tarifi-al-watani
function validateCompact(s) {
    // Format only: eighteen digits. The control key is not checked because its algorithm is
    // not published.
    return checkDigits(s, [18]);
}
// TESTS
test("covers worked cases", () => {
    assert.deepEqual(validate("10900160123456001"), { valid: false, error: "Length" });
});
