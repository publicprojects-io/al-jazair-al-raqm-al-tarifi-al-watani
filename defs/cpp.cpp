// ==== al-jazair-al-raqm-al-tarifi-al-watani
inline std::optional<error_kind> validate_compact(std::string_view s) {
    // Format only: eighteen digits. The control key is not checked because its algorithm is
    // not published.
    return check_digits(s, {18});
}
// TESTS
void test_covers_worked_cases() {
    expect("10900160123456001", error_kind::length);
}
