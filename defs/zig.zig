// ==== al-jazair-al-raqm-al-tarifi-al-watani
/// The longest compact form a valid value can have.
const max_compact_length: usize = 18;

fn validateCompact(s: []const u8) ?ErrorKind {
    // Format only: eighteen digits. The control key is not checked because its algorithm is
    // not published.
    return checkDigits(s, &.{18});
}
// TESTS
test "covers_worked_cases" {
    try expect("10900160123456001", .length);
}
