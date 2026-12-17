// ==== al-jazair-al-raqm-al-tarifi-al-watani
private static ErrorKind validateCompact(String s) {
    // Format only: eighteen digits. The control key is not checked because its algorithm is
    // not published.
    return checkDigits(s, 18);
}
// TESTS
@Test
void coversWorkedCases() {
    expect("10900160123456001", ErrorKind.LENGTH);
}
