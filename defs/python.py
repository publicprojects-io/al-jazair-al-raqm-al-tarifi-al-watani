# ==== al-jazair-al-raqm-al-tarifi-al-watani
def _validate_compact(s: str) -> ErrorKind | None:
    # Format only: eighteen digits. The control key is not checked because its algorithm is
    # not published.
    return _check_digits(s, 18)
# TESTS
def test_covers_worked_cases() -> None:
    expect("10900160123456001", ErrorKind.LENGTH)
