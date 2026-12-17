# Spec: National Identification Number (NIN) (Algeria) — C#

- **Package**: `PublicProjects.AlJazairAlRaqmAlTarifiAlWatani`
- **Source**: [`src/PublicProjects.AlJazairAlRaqmAlTarifiAlWatani/AlJazairAlRaqmAlTarifiAlWatani.cs`](../src/PublicProjects.AlJazairAlRaqmAlTarifiAlWatani/AlJazairAlRaqmAlTarifiAlWatani.cs)
- **Status**: implemented
- **Twin**: the Rust crate `al-jazair-al-raqm-al-tarifi-al-watani`, whose spec has the same rules and worked examples
- **Rules source**: Lily Design System `al-jazair-al-raqm-al-tarifi-al-watani` components and validator; [National identification number](https://en.wikipedia.org/wiki/National_identification_number)

This file is the contract for the package and the source of truth. Where the code, the
XML documentation, the README or the tests disagree with it, this file wins: fix the other file, or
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

### `AlJazairAlRaqmAlTarifiAlWatani.Compact(string value) : string`

- The identifier with its separators (space, dot, dash, slash) removed; nothing else is touched.
- Total over strings; throws `ArgumentNullException` only for null.
- Idempotent: `Compact(Compact(x)) == Compact(x)`.

| Input | `compact` |
|---|---|
| `109001601234560012` | `109001601234560012` |

## Contract

### `AlJazairAlRaqmAlTarifiAlWatani.Validate(string value) : AlJazairAlRaqmAlTarifiAlWataniError?`

- Validates the compact form; therefore validating `x` and validating `compact(x)` agree.
- Rules: Eighteen digits under Executive Decree 23-316 (2023): for a citizen, two flag digits, the last three digits of the year the birth was registered, a commune code, the birth certificate number, the register series and a two-digit control key. Foreigners and legal persons use other layouts of the same length, and the key algorithm is not published, so only the length and the digits are checked.
- The rules are tried in this order and the first broken is returned:

1. `AlJazairAlRaqmAlTarifiAlWataniError.Characters`: a character outside the identifier's alphabet, such as a letter where only digits belong, a lower-case letter, or a symbol.
2. `AlJazairAlRaqmAlTarifiAlWataniError.Length`: too few or too many characters once separators are removed.

- Nothing is repaired: no trimming to length, padding, re-casing or guessing.
- `null` means well formed, not issued.
- For every string, the result is the same as the Rust crate's `validate`
  (`Ok(())` ↔ `null`, `Err(Error::K)` ↔ `AlJazairAlRaqmAlTarifiAlWataniError.K`).

- `AlJazairAlRaqmAlTarifiAlWatani.IsValid(x)` is true exactly when `Validate(x)` is null; it is false for null.
- `AlJazairAlRaqmAlTarifiAlWatani.Parse(x)` throws `AlJazairAlRaqmAlTarifiAlWataniException` with `Error == e` exactly when `Validate(x) == e`; otherwise it holds `Compact(x)`.
- `AlJazairAlRaqmAlTarifiAlWatani.TryParse(x, out id)` returns false exactly when `Parse` would throw.
- `Value` and `ToString()` give the compact form; equality and hashing compare it.
- The constructor is private; `default` holds an empty string and was never validated.

### Error kinds

| Kind | Description | Reachable in this package |
|---|---|---|
| `AlJazairAlRaqmAlTarifiAlWataniError.Characters` | `characters that cannot appear in this identifier` | yes |
| `AlJazairAlRaqmAlTarifiAlWataniError.Length` | `the wrong number of characters` | yes |
| `AlJazairAlRaqmAlTarifiAlWataniError.Checksum` | `the check digit or check letter does not match` | no |
| `AlJazairAlRaqmAlTarifiAlWataniError.Date` | `an embedded date that is not a real calendar date` | no |
| `AlJazairAlRaqmAlTarifiAlWataniError.Structure` | `a structural rule of the scheme is broken` | no |

No error carries any part of the input.

## Worked examples

Each row is asserted by the package's tests, and by the Rust twin's.

| Input | Result |
|---|---|
| `109001601234560012` | `null` |
| `10900160123456001` | `AlJazairAlRaqmAlTarifiAlWataniError.Length` |
| `§09001601234560012` | `AlJazairAlRaqmAlTarifiAlWataniError.Characters` |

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
2. the code in `src/PublicProjects.AlJazairAlRaqmAlTarifiAlWatani/AlJazairAlRaqmAlTarifiAlWatani.cs`, and the Rust twin's;
3. the XML documentation and the README;
4. the tests, including the worked examples table above.

## References

- [National identification number](https://en.wikipedia.org/wiki/National_identification_number)
- Lily Design System `al-jazair-al-raqm-al-tarifi-al-watani-input` and `al-jazair-al-raqm-al-tarifi-al-watani-view` component documentation.
