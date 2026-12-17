# ==== al-jazair-al-raqm-al-tarifi-al-watani
def validate_compact(s)
  # Format only: eighteen digits. The control key is not checked because its algorithm is
  # not published.
  check_digits(s, 18)
end
# TESTS
def test_covers_worked_cases
  assert_kind "10900160123456001", :length
end
