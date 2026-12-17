# Spec: National Identification Number (NIN) (Algeria) — C

- **Package**: `al-jazair-al-raqm-al-tarifi-al-watani-with-c`
- **Source**: [`src/al_jazair_al_raqm_al_tarifi_al_watani.c`](../src/al_jazair_al_raqm_al_tarifi_al_watani.c)
- **Status**: implemented
- **Twin**: the Rust crate `al-jazair-al-raqm-al-tarifi-al-watani`, whose spec has the same rules and worked examples
- **Rules source**: Lily Design System `al-jazair-al-raqm-al-tarifi-al-watani` components and validator; [National identification number](https://en.wikipedia.org/wiki/National_identification_number)

This file is the contract for the package and the source of truth. Where the code, the
Doxygen comments, the README or the tests disagree with it, this file wins: fix the other file, or
change this spec on purpose and bring the others, and the Rust twin, into line in the same change.

## Identifier

| | |
|---|---|
| Country | Algeria (الجزائر (al-Jazāʾir)) |
| ISO 3166 code | `DZ` |
| Identifier | National Identification Number (NIN) |
| Native name | الرقم التعريفي الوطني الوحيد / Numéro d'identification national (NIN) |
| Check digit | none published |

Eighteen digits under Executive Decree 23-316 of 2023. For a citizen: two flag digits (sex, the kind of birth record, birth in Algeria or abroad), the last three digits of the year the birth was registered, a four-digit commune code, the five-digit birth certificate number, a two-digit register series and a two-digit control key. Foreigners and legal persons use other layouts of the same length. The control-key algorithm is not published, so only the length and digits can be checked.

Where a person finds it: Printed on the Algerian biometric national identity card and passport, and on the birth certificate extract (extrait d'acte de naissance, form 12S).

## Format

Eighteen digits under Executive Decree 23-316 of 2023. For a citizen: two flag digits (sex, the kind of birth record, birth in Algeria or abroad), the last three digits of the year the birth was registered, a four-digit commune code, the five-digit birth certificate number, a two-digit register series and a two-digit control key. Foreigners and legal persons use other layouts of the same length. The control-key algorithm is not published, so only the length and digits can be checked.

## Normalization

### `size_t al_jazair_al_raqm_al_tarifi_al_watani_compact(const char *value, char *out, size_t out_size)`

- The identifier with its separators (space, dot, dash, slash) removed; nothing else is touched.
- Total over strings; `NULL` compacts to the empty string; returns the full length and writes at most `out_size` bytes, NUL included.
- Idempotent: `compact(compact(x)) == compact(x)`.

| Input | `compact` |
|---|---|
| `109001601234560012` | `109001601234560012` |

## Contract

### `al_jazair_al_raqm_al_tarifi_al_watani_result al_jazair_al_raqm_al_tarifi_al_watani_validate(const char *value)`

- Validates the compact form; therefore validating `x` and validating `compact(x)` agree.
- Rules: Eighteen digits under Executive Decree 23-316 (2023): for a citizen, two flag digits, the last three digits of the year the birth was registered, a commune code, the birth certificate number, the register series and a two-digit control key. Foreigners and legal persons use other layouts of the same length, and the key algorithm is not published, so only the length and the digits are checked.
- The rules are tried in this order and the first broken is returned:

1. `AL_JAZAIR_AL_RAQM_AL_TARIFI_AL_WATANI_CHARACTERS`: a character outside the identifier's alphabet, such as a letter where only digits belong, a lower-case letter, or a symbol.
2. `AL_JAZAIR_AL_RAQM_AL_TARIFI_AL_WATANI_LENGTH`: too few or too many characters once separators are removed.

- Nothing is repaired: no trimming to length, padding, re-casing or guessing.
- `AL_JAZAIR_AL_RAQM_AL_TARIFI_AL_WATANI_OK` means well formed, not issued.
- For every string, the result is the same as the Rust crate's `validate`
  (`Ok(())` ↔ `AL_JAZAIR_AL_RAQM_AL_TARIFI_AL_WATANI_OK`, `Err(Error::K)` ↔ `AL_JAZAIR_AL_RAQM_AL_TARIFI_AL_WATANI_K`).

- `al_jazair_al_raqm_al_tarifi_al_watani_validate` returns `AL_JAZAIR_AL_RAQM_AL_TARIFI_AL_WATANI_OK` (zero) or exactly one of the five error kinds; `NULL` gives `AL_JAZAIR_AL_RAQM_AL_TARIFI_AL_WATANI_CHARACTERS`.
- `al_jazair_al_raqm_al_tarifi_al_watani_is_valid(x)` is true exactly when `al_jazair_al_raqm_al_tarifi_al_watani_validate(x)` is `AL_JAZAIR_AL_RAQM_AL_TARIFI_AL_WATANI_OK`.
- `al_jazair_al_raqm_al_tarifi_al_watani_compact(x, out, size)` returns the length of the compact form and, when `out` is not `NULL` and `size` is not zero, writes as much of it as fits followed by a NUL (as `snprintf` does); `out` may be `NULL` (then nothing is written).
- `al_jazair_al_raqm_al_tarifi_al_watani_parse(x, &v)` returns what `al_jazair_al_raqm_al_tarifi_al_watani_validate(x)` returns; on `AL_JAZAIR_AL_RAQM_AL_TARIFI_AL_WATANI_OK`, `v.compact` holds the compact form, otherwise the empty string.
- `al_jazair_al_raqm_al_tarifi_al_watani_describe(k)` returns the fixed description of `k`, the same text as the Rust crate's `Display`.

### Error kinds

| Kind | Description | Reachable in this package |
|---|---|---|
| `AL_JAZAIR_AL_RAQM_AL_TARIFI_AL_WATANI_CHARACTERS` | `characters that cannot appear in this identifier` | yes |
| `AL_JAZAIR_AL_RAQM_AL_TARIFI_AL_WATANI_LENGTH` | `the wrong number of characters` | yes |
| `AL_JAZAIR_AL_RAQM_AL_TARIFI_AL_WATANI_CHECKSUM` | `the check digit or check letter does not match` | no |
| `AL_JAZAIR_AL_RAQM_AL_TARIFI_AL_WATANI_DATE` | `an embedded date that is not a real calendar date` | no |
| `AL_JAZAIR_AL_RAQM_AL_TARIFI_AL_WATANI_STRUCTURE` | `a structural rule of the scheme is broken` | no |

No error carries any part of the input.

## Worked examples

Each row is asserted by the package's tests, and by the Rust twin's.

| Input | Result |
|---|---|
| `109001601234560012` | `AL_JAZAIR_AL_RAQM_AL_TARIFI_AL_WATANI_OK` |
| `10900160123456001` | `AL_JAZAIR_AL_RAQM_AL_TARIFI_AL_WATANI_LENGTH` |
| `§09001601234560012` | `AL_JAZAIR_AL_RAQM_AL_TARIFI_AL_WATANI_CHARACTERS` |

## Invariants

- Pure: no I/O, no global state, no locale; the same input always gives the same result.
- Total: no string makes validation fail with anything other than an error kind, including empty
  strings, multi-byte characters at any position and strings of any length.
- No runtime dependencies, no code shared with other packages.
- Errors never echo the input.

## Out of scope

- Whether the identifier was issued, is current, or belongs to a particular person.
- Formatting an identifier for display with separators.
- Other identifiers issued by the same authority with a different shape.

## Change workflow

A change to a rule, a signature or an error condition updates, together and in the same change:

1. this file, and the Rust twin's spec;
2. the code in `src/al_jazair_al_raqm_al_tarifi_al_watani.c`, and the Rust twin's;
3. the Doxygen comments and the README;
4. the tests, including the worked examples table above.

## References

- [National identification number](https://en.wikipedia.org/wiki/National_identification_number)
- Lily Design System `al-jazair-al-raqm-al-tarifi-al-watani-input` and `al-jazair-al-raqm-al-tarifi-al-watani-view` component documentation.
