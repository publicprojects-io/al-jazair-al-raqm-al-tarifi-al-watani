# al-jazair-al-raqm-al-tarifi-al-watani-with-ruby

Validate the **National Identification Number (NIN)** of **Algeria** — الرقم التعريفي الوطني الوحيد / Numéro d'identification national (NIN) (الجزائر (al-Jazāʾir)) — in Ruby.

- No runtime dependencies.
- One function to check a value, one type to carry a checked value.
- Every error names the rule that failed.
- Rules and worked examples are written down in a [specification](spec/index.md).
- The Ruby twin of the Rust crate [`al-jazair-al-raqm-al-tarifi-al-watani`](https://github.com/publicprojects-io/al-jazair-al-raqm-al-tarifi-al-watani/tree/main/implementations/rust): same rules, same results.

## Introduction

Eighteen digits under Executive Decree 23-316 of 2023. For a citizen: two flag digits (sex, the kind of birth record, birth in Algeria or abroad), the last three digits of the year the birth was registered, a four-digit commune code, the five-digit birth certificate number, a two-digit register series and a two-digit control key. Foreigners and legal persons use other layouts of the same length. The control-key algorithm is not published, so only the length and digits can be checked.

**Where to find it:** Printed on the Algerian biometric national identity card and passport, and on the birth certificate extract (extrait d'acte de naissance, form 12S).

| | |
|---|---|
| Country | Algeria (الجزائر (al-Jazāʾir)), ISO 3166 code `DZ` |
| Identifier | National Identification Number (NIN) |
| Native name | الرقم التعريفي الوطني الوحيد / Numéro d'identification national (NIN) |
| Check digit | none published; format rules only |

People mistype identifiers. A check digit, where the scheme has one, catches most single-digit
mistakes and swapped neighbours; format and date rules catch much of the rest. Validating at
the point of entry turns a silent data-quality problem into an immediate, specific message.

Validation is not verification. A valid value is well formed; only the issuing authority can say
whether it was issued, and to whom.

## Installation

```sh
gem install publicprojects-al-jazair-al-raqm-al-tarifi-al-watani
```

Or in a Gemfile:

```ruby
gem "publicprojects-al-jazair-al-raqm-al-tarifi-al-watani"
```

The gem needs Ruby 3.0 or later and has no dependencies. Load it with `require "publicprojects/al_jazair_al_raqm_al_tarifi_al_watani"`; everything lives in the module `PublicProjects::AlJazairAlRaqmAlTarifiAlWatani`, so gems of this family can be loaded together.

## Quick start

```ruby
require "publicprojects/al_jazair_al_raqm_al_tarifi_al_watani"

# A well-formed value passes.
PublicProjects::AlJazairAlRaqmAlTarifiAlWatani.validate("109001601234560012") # => nil
PublicProjects::AlJazairAlRaqmAlTarifiAlWatani.valid?("109001601234560012") # => true

# A malformed value fails with the rule it broke.
PublicProjects::AlJazairAlRaqmAlTarifiAlWatani.validate("§09001601234560012") # => :characters
```

## Tutorial

### 1. Validate what the user typed

```ruby
require "publicprojects/al_jazair_al_raqm_al_tarifi_al_watani"

typed = "109001601234560012"
PublicProjects::AlJazairAlRaqmAlTarifiAlWatani.validate(typed) # => nil
PublicProjects::AlJazairAlRaqmAlTarifiAlWatani.valid?(typed) # => true
```

### 2. Tell the user what is wrong

```ruby
require "publicprojects/al_jazair_al_raqm_al_tarifi_al_watani"

messages = {
  characters: "This number contains characters that are not allowed.",
  length: "This number has the wrong number of characters.",
  checksum: "This number looks mistyped: its check digit does not match.",
  date: "The date of birth in this number is not a real date.",
  structure: "This number does not follow the issuing rules."
}

error = PublicProjects::AlJazairAlRaqmAlTarifiAlWatani.validate("§09001601234560012")
error # => :characters
messages.fetch(error) # => "This number contains characters that are not allowed."
```

### 3. Keep the validated value

```ruby
require "publicprojects/al_jazair_al_raqm_al_tarifi_al_watani"

number = PublicProjects::AlJazairAlRaqmAlTarifiAlWatani::Identifier.parse("109001601234560012")
number.value # => "109001601234560012"
number.to_s # => "109001601234560012"
"stored #{number.value.length} characters" # => "stored 18 characters"
```

### 4. Normalize before storing

```ruby
require "publicprojects/al_jazair_al_raqm_al_tarifi_al_watani"

PublicProjects::AlJazairAlRaqmAlTarifiAlWatani.compact("109001601234560012") # => "109001601234560012"
```

### 5. Check many values at once

```ruby
require "publicprojects/al_jazair_al_raqm_al_tarifi_al_watani"

inputs = ["109001601234560012", "§09001601234560012", ""]
inputs.select { |value| PublicProjects::AlJazairAlRaqmAlTarifiAlWatani.valid?(value) } # => ["109001601234560012"]
inputs.count { |value| PublicProjects::AlJazairAlRaqmAlTarifiAlWatani.validate(value) } # => 2
```

### 6. Catch an invalid value

```ruby
require "publicprojects/al_jazair_al_raqm_al_tarifi_al_watani"

error =
  begin
    PublicProjects::AlJazairAlRaqmAlTarifiAlWatani::Identifier.parse("§09001601234560012")
  rescue PublicProjects::AlJazairAlRaqmAlTarifiAlWatani::Error => e
    e
  end
error.kind # => :characters
error.message # => "characters that cannot appear in this identifier"
PublicProjects::AlJazairAlRaqmAlTarifiAlWatani.describe(:characters) # => "characters that cannot appear in this identifier"

PublicProjects::AlJazairAlRaqmAlTarifiAlWatani::Identifier.try_parse("§09001601234560012") # => nil
```

## Examples

Every row below is a test in this package.

| Input | Result |
|---|---|
| `109001601234560012` | `nil` |
| `10900160123456001` | `:length` |
| `§09001601234560012` | `:characters` |

## Format

Eighteen digits under Executive Decree 23-316 of 2023. For a citizen: two flag digits (sex, the kind of birth record, birth in Algeria or abroad), the last three digits of the year the birth was registered, a four-digit commune code, the five-digit birth certificate number, a two-digit register series and a two-digit control key. Foreigners and legal persons use other layouts of the same length. The control-key algorithm is not published, so only the length and digits can be checked.

## Validation rules

Eighteen digits under Executive Decree 23-316 (2023): for a citizen, two flag digits, the last three digits of the year the birth was registered, a commune code, the birth certificate number, the register series and a two-digit control key. Foreigners and legal persons use other layouts of the same length, and the key algorithm is not published, so only the length and the digits are checked.

The rules run in order, and the first one broken is reported:

| Kind | Meaning for this identifier | Example input |
|---|---|---|
| `:characters` | a character outside the identifier's alphabet, such as a letter where only digits belong, a lower-case letter, or a symbol | `§09001601234560012` |
| `:length` | too few or too many characters once separators are removed | `10900160123456001` |

Nothing is repaired: a value is never trimmed, padded, re-cased or guessed. A value that breaks a
rule is reported, so the person who typed it can correct it.

## API

| Item | Purpose |
|---|---|
| `PublicProjects::AlJazairAlRaqmAlTarifiAlWatani.validate(value) -> Symbol or nil` | Check a value; on failure, name the rule it broke. |
| `PublicProjects::AlJazairAlRaqmAlTarifiAlWatani.valid?(value) -> true or false` | Check a value when only yes or no matters. |
| `PublicProjects::AlJazairAlRaqmAlTarifiAlWatani.compact(value) -> String` | The normalized form that is validated and stored. |
| `PublicProjects::AlJazairAlRaqmAlTarifiAlWatani.describe(kind) -> String` | A fixed description of an error kind. |
| `PublicProjects::AlJazairAlRaqmAlTarifiAlWatani::Identifier` | A validated, frozen value: `.parse(value)` or `.new(value)` (raise `Error`), `.try_parse(value)` (returns `nil`), `#value`, `#to_s`; `==`, `eql?`, `hash` and `<=>` use the compact form. |
| `PublicProjects::AlJazairAlRaqmAlTarifiAlWatani::Error` | Raised by `parse`; `#kind` names the rule (`:characters`, `:length`, `:checksum`, `:date`, `:structure`). Subclass of `ArgumentError`. |
| `PublicProjects::AlJazairAlRaqmAlTarifiAlWatani::KINDS` | The five error kinds, in order. |

A value that is not a `String` is a programming error, not invalid data: every function raises `TypeError` for it. Input is read as UTF-8: a string in another encoding is converted, and invalid bytes never raise (they are reported as `:characters` like any other character outside the scheme). Full documentation is in the YARD comments (`yard doc`).

## Design

- **Specification first.** [spec/index.md](spec/index.md) is the contract. A change to a rule
  changes the spec, the code, the YARD documentation comments and the tests together.
- **Report, never repair.** Invalid input is reported, not corrected.
- **Total.** Validation returns for every string, including empty strings and any Unicode. A
  test feeds it multi-byte characters at every position.
- **Standalone.** No runtime dependencies, and no code shared with the other identifier
  packages in its family: it carries its own copy of every helper it uses.
- **Strict.** Warning-free under `ruby -w`; frozen string literals; ASCII-only character tests (explicit ranges such as `[0-9]`, never `[[:digit:]]`, which accepts other scripts), as the Rust crate's byte tests.
- **Same as Rust.** Results match the Rust crate `al-jazair-al-raqm-al-tarifi-al-watani` for every input.

## Privacy and security

A national identifier is personal data, and in many countries a sensitive one. Validate it where
it is entered; store it only where it is needed; keep it out of logs, URLs, analytics and error
messages. This package never logs, stores or transmits anything, and its errors carry no part
of the input.

## Limitations

- A valid value is well formed, not necessarily issued, current or belonging to the person who
  presents it. Only the issuing authority can confirm that.
- Only published rules are applied. This scheme publishes no check-digit algorithm, so format rules are all that can be checked.
- Rules follow the scheme as documented in the references below; issuing practice can change.

## Development

```sh
rake test               # unit tests, worked examples and the README examples
ruby -wc lib/**/*.rb     # syntax and warnings
gem build *.gemspec
```

## References

- [National identification number](https://en.wikipedia.org/wiki/National_identification_number)
- [Specification](spec/index.md)
- Lily Design System `al-jazair-al-raqm-al-tarifi-al-watani-input` and `al-jazair-al-raqm-al-tarifi-al-watani-view` components, whose documented format
  and validator this package follows.

## License

MIT, Apache-2.0, BSD-3-Clause, GPL-2.0-only, GPL-3.0-only, OGL-UK-3.0, CC-BY-SA-4.0; see [LICENSE.md](LICENSE.md).
