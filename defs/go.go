// ==== al-jazair-al-raqm-al-tarifi-al-watani
func validateCompact(s string) ErrorKind {
	// Format only: eighteen digits. The control key is not checked because its algorithm is
	// not published.
	return checkDigits(s, 18)
}
// TESTS
func TestCoversWorkedCases(t *testing.T) {
	expect(t, "10900160123456001", Length)
}
