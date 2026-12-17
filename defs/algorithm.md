## Steps

The input `s` is the compact form of the value (see [Normalization](format.md#normalization)).

This identifier is checked for format only: the control key (the last two digits)
has no published algorithm, and foreigners and legal persons use other layouts of the same
length, so no checksum or field rule is applied.

1. **Characters and length.** Every character of `s` must be an ASCII digit, else report
   `Characters`; `len(s)` must be 18, else report `Length`. This is
   `check_digits(s, [18])`.
2. Accept.

## Pseudocode

```text
function validate_compact(s):
    check_digits(s, [18])                                     # Characters, Length
    accept
```

## Notes

- Non-ASCII input: a non-ASCII character is never a digit, so it fails step 1 and is always
  reported as `Characters`; so is the empty string. Any string of 18 ASCII digits is accepted.
- The citizen layout (two flag digits, three year digits, commune code, birth certificate
  number, register series, two-digit key) is not checked field by field.
