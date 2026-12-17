# al-jazair-al-raqm-al-tarifi-al-watani-with-php

Validate the **National Identification Number (NIN)** of **Algeria** — الرقم التعريفي الوطني الوحيد / Numéro d'identification national (NIN) (الجزائر (al-Jazāʾir)) — in PHP.

- No runtime dependencies.
- One function to check a value, one type to carry a checked value.
- Every error names the rule that failed.
- Rules and worked examples are written down in a [specification](spec/index.md).
- The PHP twin of the Rust crate [`al-jazair-al-raqm-al-tarifi-al-watani`](https://github.com/publicprojects-io/al-jazair-al-raqm-al-tarifi-al-watani/tree/main/implementations/rust): same rules, same results.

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
composer require publicprojects/al-jazair-al-raqm-al-tarifi-al-watani-with-php
```

The package needs PHP 8.1 or later and no extension beyond the core. Its namespace is `PublicProjects\AlJazairAlRaqmAlTarifiAlWatani`, so it can be used alongside the other identifier packages of this family.

## Quick start

```php
use PublicProjects\AlJazairAlRaqmAlTarifiAlWatani\AlJazairAlRaqmAlTarifiAlWatani;

// A well-formed value passes.
AlJazairAlRaqmAlTarifiAlWatani::validate('109001601234560012'); // null
AlJazairAlRaqmAlTarifiAlWatani::isValid('109001601234560012'); // true

// A malformed value fails with the rule it broke.
AlJazairAlRaqmAlTarifiAlWatani::validate('§09001601234560012'); // ErrorKind::Characters
```

## Tutorial

### 1. Validate what the user typed

```php
use PublicProjects\AlJazairAlRaqmAlTarifiAlWatani\AlJazairAlRaqmAlTarifiAlWatani;

$typed = '109001601234560012';
if (AlJazairAlRaqmAlTarifiAlWatani::validate($typed) === null) {
    // Accept the value.
    echo "accepted\n";
}

// Prints:
// accepted
```

### 2. Tell the user what is wrong

```php
use PublicProjects\AlJazairAlRaqmAlTarifiAlWatani\AlJazairAlRaqmAlTarifiAlWatani;
use PublicProjects\AlJazairAlRaqmAlTarifiAlWatani\ErrorKind;

$message = fn (ErrorKind $error): string => match ($error) {
    ErrorKind::Characters => 'This number contains characters that are not allowed.',
    ErrorKind::Length => 'This number has the wrong number of characters.',
    ErrorKind::Checksum => 'This number looks mistyped: its check digit does not match.',
    ErrorKind::Date => 'The date of birth in this number is not a real date.',
    ErrorKind::Structure => 'This number does not follow the issuing rules.',
};

$error = AlJazairAlRaqmAlTarifiAlWatani::validate('§09001601234560012');
if ($error !== null) {
    echo $message($error), "\n";
}

// Prints:
// This number contains characters that are not allowed.
```

### 3. Keep the validated value

```php
use PublicProjects\AlJazairAlRaqmAlTarifiAlWatani\AlJazairAlRaqmAlTarifiAlWatani;

$id = AlJazairAlRaqmAlTarifiAlWatani::parse('109001601234560012');
echo $id, "\n";
echo 'stored ', strlen($id->value()), " characters\n";

// Prints:
// 109001601234560012
// stored 18 characters
```

### 4. Normalize before storing

```php
use PublicProjects\AlJazairAlRaqmAlTarifiAlWatani\AlJazairAlRaqmAlTarifiAlWatani;

echo AlJazairAlRaqmAlTarifiAlWatani::compact('109001601234560012'), "\n";

// Prints:
// 109001601234560012
```

### 5. Check many values at once

```php
use PublicProjects\AlJazairAlRaqmAlTarifiAlWatani\AlJazairAlRaqmAlTarifiAlWatani;

$inputs = ['109001601234560012', '§09001601234560012', ''];
$accepted = array_values(array_filter($inputs, AlJazairAlRaqmAlTarifiAlWatani::isValid(...)));
$problems = count($inputs) - count($accepted);
echo count($accepted), ' ', $problems, "\n";

// Prints:
// 1 2
```

### 6. Catch an invalid value

```php
use PublicProjects\AlJazairAlRaqmAlTarifiAlWatani\AlJazairAlRaqmAlTarifiAlWatani;
use PublicProjects\AlJazairAlRaqmAlTarifiAlWatani\IdentifierException;

try {
    AlJazairAlRaqmAlTarifiAlWatani::parse('§09001601234560012');
} catch (IdentifierException $e) {
    echo $e->kind()->name, "\n";
    echo $e->getMessage(), "\n";
}
echo AlJazairAlRaqmAlTarifiAlWatani::tryParse('§09001601234560012') === null ? 'null' : 'parsed', "\n";

// Prints:
// Characters
// characters that cannot appear in this identifier
// null
```

## Examples

Every row below is a test in this package.

| Input | Result |
|---|---|
| `109001601234560012` | `null` |
| `10900160123456001` | `ErrorKind::Length` |
| `§09001601234560012` | `ErrorKind::Characters` |

## Format

Eighteen digits under Executive Decree 23-316 of 2023. For a citizen: two flag digits (sex, the kind of birth record, birth in Algeria or abroad), the last three digits of the year the birth was registered, a four-digit commune code, the five-digit birth certificate number, a two-digit register series and a two-digit control key. Foreigners and legal persons use other layouts of the same length. The control-key algorithm is not published, so only the length and digits can be checked.

## Validation rules

Eighteen digits under Executive Decree 23-316 (2023): for a citizen, two flag digits, the last three digits of the year the birth was registered, a commune code, the birth certificate number, the register series and a two-digit control key. Foreigners and legal persons use other layouts of the same length, and the key algorithm is not published, so only the length and the digits are checked.

The rules run in order, and the first one broken is reported:

| Kind | Meaning for this identifier | Example input |
|---|---|---|
| `ErrorKind::Characters` | a character outside the identifier's alphabet, such as a letter where only digits belong, a lower-case letter, or a symbol | `§09001601234560012` |
| `ErrorKind::Length` | too few or too many characters once separators are removed | `10900160123456001` |

Nothing is repaired: a value is never trimmed, padded, re-cased or guessed. A value that breaks a
rule is reported, so the person who typed it can correct it.

## API

| Item | Purpose |
|---|---|
| `AlJazairAlRaqmAlTarifiAlWatani::validate(string $value): ?ErrorKind` | Check a value; on failure, name the rule it broke. |
| `AlJazairAlRaqmAlTarifiAlWatani::isValid(string $value): bool` | Check a value when only yes or no matters. |
| `AlJazairAlRaqmAlTarifiAlWatani::compact(string $value): string` | The normalized form that is validated and stored. |
| `AlJazairAlRaqmAlTarifiAlWatani` | A validated value: `parse` (throws), `tryParse` (returns `null`), `value`, `__toString`, `equals`, `jsonSerialize`. |
| `ErrorKind` | A string-backed enum: `Characters`, `Length`, `Checksum`, `Date`, `Structure`; `description()` gives a fixed description. |
| `IdentifierException` | Thrown by `parse`; `kind()` names the rule. Extends `InvalidArgumentException`. |

Every method takes a `string` under `declare(strict_types=1)`; a non-string is a `TypeError`, not invalid data. Full documentation is in the PHPDoc comments.

## Design

- **Specification first.** [spec/index.md](spec/index.md) is the contract. A change to a rule
  changes the spec, the code, the PHPDoc and the tests together.
- **Report, never repair.** Invalid input is reported, not corrected.
- **Total.** Validation returns for every string, including empty strings and any Unicode. A
  test feeds it multi-byte characters at every position.
- **Standalone.** No runtime dependencies, and no code shared with the other identifier
  packages in its family: it carries its own copy of every helper it uses.
- **Strict.** `declare(strict_types=1)` in every file; checked by PHPStan at its highest level; the class is final and immutable.
- **Bytes, like Rust.** PHP strings are bytes, as Rust's are, so the validator reads them byte by byte with ASCII-only tests; no `mbstring` needed.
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
composer install
vendor/bin/phpunit   # unit tests, worked examples and the README examples
```

## References

- [National identification number](https://en.wikipedia.org/wiki/National_identification_number)
- [Specification](spec/index.md)
- Lily Design System `al-jazair-al-raqm-al-tarifi-al-watani-input` and `al-jazair-al-raqm-al-tarifi-al-watani-view` components, whose documented format
  and validator this package follows.

## License

MIT, Apache-2.0, BSD-3-Clause, GPL-2.0-only, GPL-3.0-only, OGL-UK-3.0, CC-BY-SA-4.0; see [LICENSE.md](LICENSE.md).
