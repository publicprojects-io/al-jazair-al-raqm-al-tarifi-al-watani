// ==== al-jazair-al-raqm-al-tarifi-al-watani
private static E? ValidateCompact(string s)
{
    // Format only: eighteen digits. The control key is not checked because its algorithm is
    // not published.
    return CheckDigits(s, 18);
}
// TESTS
/// <summary>Covers worked cases.</summary>
[Fact]
public void CoversWorkedCases()
{
    Assert.Equal(E.Length, Id.Validate("10900160123456001"));
}
