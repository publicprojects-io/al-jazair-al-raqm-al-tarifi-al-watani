// ==== al-jazair-al-raqm-al-tarifi-al-watani
static E validate_compact(const char *s, size_t n) {
    // Format only: eighteen digits. The control key is not checked because its algorithm is
    // not published.
    return check_digits(s, n, (const size_t[]){18}, 1);
}
// TESTS
static void test_covers_worked_cases(void) {
    expect("10900160123456001", E_LENGTH);
}
