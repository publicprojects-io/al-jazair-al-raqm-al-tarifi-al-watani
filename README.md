# National Identification Number (NIN) (Algeria)

Validate the **National Identification Number (NIN)** of **Algeria** — الرقم التعريفي الوطني الوحيد / Numéro d'identification national (NIN) (الجزائر (al-Jazāʾir)) across
15 programming languages, backed by a single language-neutral specification.

## At a glance

| | |
|---|---|
| Country | Algeria (الجزائر (al-Jazāʾir)), ISO 3166 code `DZ` |
| Identifier | National Identification Number (NIN) |
| Native name | الرقم التعريفي الوطني الوحيد / Numéro d'identification national (NIN) |
| Example | `109001601234560012` (compact form `109001601234560012`) |
| Check digit | none published; format rules only |
| Error kinds reported | `Characters`, `Length` |

Eighteen digits under Executive Decree 23-316 of 2023. For a citizen: two flag digits (sex, the kind of birth record, birth in Algeria or abroad), the last three digits of the year the birth was registered, a four-digit commune code, the five-digit birth certificate number, a two-digit register series and a two-digit control key. Foreigners and legal persons use other layouts of the same length. The control-key algorithm is not published, so only the length and digits can be checked.

**Where to find it:** Printed on the Algerian biometric national identity card and passport, and on the birth certificate extract (extrait d'acte de naissance, form 12S).

## Format and validation rules

**Format:** Eighteen digits under Executive Decree 23-316 of 2023. For a citizen: two flag digits (sex, the kind of birth record, birth in Algeria or abroad), the last three digits of the year the birth was registered, a four-digit commune code, the five-digit birth certificate number, a two-digit register series and a two-digit control key. Foreigners and legal persons use other layouts of the same length. The control-key algorithm is not published, so only the length and digits can be checked.

**Rules:** Eighteen digits under Executive Decree 23-316 (2023): for a citizen, two flag digits, the last three digits of the year the birth was registered, a commune code, the birth certificate number, the register series and a two-digit control key. Foreigners and legal persons use other layouts of the same length, and the key algorithm is not published, so only the length and the digits are checked.

Validation is not verification: a valid value is well formed, not proof that the identifier was
issued or belongs to a particular person.

## Specification

- [Language-neutral specification](../specifications/al-jazair-al-raqm-al-tarifi-al-watani-with-specifications/spec/index.md)
- [Algorithm (pseudocode)](../specifications/al-jazair-al-raqm-al-tarifi-al-watani-with-specifications/spec/algorithm.md)
- [Test vectors (JSON)](../specifications/al-jazair-al-raqm-al-tarifi-al-watani-with-specifications/test-vectors.json)
- [National identification number](https://en.wikipedia.org/wiki/National_identification_number)

## Implementations

Every package is standalone, has zero runtime dependencies, and agrees with the Rust reference
crate on every input:

| Language | Package | Documentation | Package spec |
|---|---|---|---|
| C | [`al-jazair-al-raqm-al-tarifi-al-watani-c`](al-jazair-al-raqm-al-tarifi-al-watani-c/) | [README](al-jazair-al-raqm-al-tarifi-al-watani-c/README.md) | [spec](al-jazair-al-raqm-al-tarifi-al-watani-c/spec/index.md) |
| C++ | [`al-jazair-al-raqm-al-tarifi-al-watani-cpp`](al-jazair-al-raqm-al-tarifi-al-watani-cpp/) | [README](al-jazair-al-raqm-al-tarifi-al-watani-cpp/README.md) | [spec](al-jazair-al-raqm-al-tarifi-al-watani-cpp/spec/index.md) |
| C# | [`al-jazair-al-raqm-al-tarifi-al-watani-csharp`](al-jazair-al-raqm-al-tarifi-al-watani-csharp/) | [README](al-jazair-al-raqm-al-tarifi-al-watani-csharp/README.md) | [spec](al-jazair-al-raqm-al-tarifi-al-watani-csharp/spec/index.md) |
| Elixir | [`al-jazair-al-raqm-al-tarifi-al-watani-elixir`](al-jazair-al-raqm-al-tarifi-al-watani-elixir/) | [README](al-jazair-al-raqm-al-tarifi-al-watani-elixir/README.md) | [spec](al-jazair-al-raqm-al-tarifi-al-watani-elixir/spec/index.md) |
| Go | [`al-jazair-al-raqm-al-tarifi-al-watani-go`](al-jazair-al-raqm-al-tarifi-al-watani-go/) | [README](al-jazair-al-raqm-al-tarifi-al-watani-go/README.md) | [spec](al-jazair-al-raqm-al-tarifi-al-watani-go/spec/index.md) |
| Java | [`al-jazair-al-raqm-al-tarifi-al-watani-java`](al-jazair-al-raqm-al-tarifi-al-watani-java/) | [README](al-jazair-al-raqm-al-tarifi-al-watani-java/README.md) | [spec](al-jazair-al-raqm-al-tarifi-al-watani-java/spec/index.md) |
| JavaScript | [`al-jazair-al-raqm-al-tarifi-al-watani-javascript`](al-jazair-al-raqm-al-tarifi-al-watani-javascript/) | [README](al-jazair-al-raqm-al-tarifi-al-watani-javascript/README.md) | [spec](al-jazair-al-raqm-al-tarifi-al-watani-javascript/spec/index.md) |
| Kotlin | [`al-jazair-al-raqm-al-tarifi-al-watani-kotlin`](al-jazair-al-raqm-al-tarifi-al-watani-kotlin/) | [README](al-jazair-al-raqm-al-tarifi-al-watani-kotlin/README.md) | [spec](al-jazair-al-raqm-al-tarifi-al-watani-kotlin/spec/index.md) |
| PHP | [`al-jazair-al-raqm-al-tarifi-al-watani-php`](al-jazair-al-raqm-al-tarifi-al-watani-php/) | [README](al-jazair-al-raqm-al-tarifi-al-watani-php/README.md) | [spec](al-jazair-al-raqm-al-tarifi-al-watani-php/spec/index.md) |
| Python | [`al-jazair-al-raqm-al-tarifi-al-watani-python`](al-jazair-al-raqm-al-tarifi-al-watani-python/) | [README](al-jazair-al-raqm-al-tarifi-al-watani-python/README.md) | [spec](al-jazair-al-raqm-al-tarifi-al-watani-python/spec/index.md) |
| Ruby | [`al-jazair-al-raqm-al-tarifi-al-watani-ruby`](al-jazair-al-raqm-al-tarifi-al-watani-ruby/) | [README](al-jazair-al-raqm-al-tarifi-al-watani-ruby/README.md) | [spec](al-jazair-al-raqm-al-tarifi-al-watani-ruby/spec/index.md) |
| Rust | [`al-jazair-al-raqm-al-tarifi-al-watani-rust`](al-jazair-al-raqm-al-tarifi-al-watani-rust/) | [README](al-jazair-al-raqm-al-tarifi-al-watani-rust/README.md) | [spec](al-jazair-al-raqm-al-tarifi-al-watani-rust/spec/index.md) |
| Swift | [`al-jazair-al-raqm-al-tarifi-al-watani-swift`](al-jazair-al-raqm-al-tarifi-al-watani-swift/) | [README](al-jazair-al-raqm-al-tarifi-al-watani-swift/README.md) | [spec](al-jazair-al-raqm-al-tarifi-al-watani-swift/spec/index.md) |
| TypeScript | [`al-jazair-al-raqm-al-tarifi-al-watani-typescript`](al-jazair-al-raqm-al-tarifi-al-watani-typescript/) | [README](al-jazair-al-raqm-al-tarifi-al-watani-typescript/README.md) | [spec](al-jazair-al-raqm-al-tarifi-al-watani-typescript/spec/index.md) |
| Zig | [`al-jazair-al-raqm-al-tarifi-al-watani-zig`](al-jazair-al-raqm-al-tarifi-al-watani-zig/) | [README](al-jazair-al-raqm-al-tarifi-al-watani-zig/README.md) | [spec](al-jazair-al-raqm-al-tarifi-al-watani-zig/spec/index.md) |

## Privacy and security

A national identifier is personal data. Validate it at the point of entry, store it only where
needed, and keep it out of logs, URLs, analytics, and error messages. None of these packages log,
store, or transmit input, and their errors carry no part of the rejected value.

## License

MIT, Apache-2.0, BSD-3-Clause, GPL-2.0-only, GPL-3.0-only, OGL-UK-3.0, CC-BY-SA-4.0; see [LICENSE.md](../LICENSE.md).
