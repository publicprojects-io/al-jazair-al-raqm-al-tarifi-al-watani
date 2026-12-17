# ==== al-jazair-al-raqm-al-tarifi-al-watani
defp validate_compact(s) do
  # Format only: eighteen digits. The control key is not checked because its algorithm is
  # not published.
  check_digits(s, [18])
end
# TESTS
test "covers worked cases" do
  expect("10900160123456001", :length)
end
