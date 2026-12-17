// ==== al-jazair-al-raqm-al-tarifi-al-watani
private fun validateCompact(s: String): ErrorKind? {
    // Format only: eighteen digits. The control key is not checked because its algorithm is
    // not published.
    return checkDigits(s, 18)
}
// TESTS
@Test
fun coversWorkedCases() {
    expect("10900160123456001", ErrorKind.LENGTH)
}
