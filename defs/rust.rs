// ==== al-jazair-al-raqm-al-tarifi-al-watani
// EXAMPLE: "109001601234560012"
/// Eighteen digits under Executive Decree 23-316 (2023): for a citizen, two flag digits, the
/// last three digits of the year the birth was registered, a commune code, the birth
/// certificate number, the register series and a two-digit control key. Foreigners and legal
/// persons use other layouts of the same length, and the key algorithm is not published, so
/// only the length and the digits are checked.
fn validate_compact(s: &str) -> Result<(), E> {
    // Format only: eighteen digits. The control key is not checked because its algorithm is
    // not published.
    check_digits(s, &[18])
}
// TESTS
#[test]
fn covers_worked_cases() {
    assert_eq!(validate("10900160123456001"), Err(E::Length));
}
