// ==== al-jazair-al-raqm-al-tarifi-al-watani
private static function validateCompact(string $s): ?ErrorKind
{
    // Format only: eighteen digits. The control key is not checked because its algorithm is
    // not published.
    return self::checkDigits($s, [18]);
}
// TESTS
public function testCoversWorkedCases(): void
{
    $this->expect('10900160123456001', ErrorKind::Length);
}
