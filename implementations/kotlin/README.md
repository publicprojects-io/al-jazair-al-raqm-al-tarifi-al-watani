# al-jazair-al-raqm-al-tarifi-al-watani-with-kotlin

Validate the **National Identification Number (NIN)** of **Algeria** — الرقم التعريفي الوطني الوحيد / Numéro d'identification national (NIN) (الجزائر (al-Jazāʾir)) — in Kotlin.

- No runtime dependencies.
- One function to check a value, one type to carry a checked value.
- Every error names the rule that failed.
- Rules and worked examples are written down in a [specification](spec/index.md).
- The Kotlin twin of the Rust crate [`al-jazair-al-raqm-al-tarifi-al-watani`](https://github.com/publicprojects-io/al-jazair-al-raqm-al-tarifi-al-watani/tree/main/implementations/rust): same rules, same results.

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

Gradle (Kotlin DSL):

```kotlin
implementation("io.publicprojects:al-jazair-al-raqm-al-tarifi-al-watani-with-kotlin:0.1.0")
```

Maven:

```xml
<dependency>
  <groupId>io.publicprojects</groupId>
  <artifactId>al-jazair-al-raqm-al-tarifi-al-watani-with-kotlin</artifactId>
  <version>0.1.0</version>
</dependency>
```

The package targets the JVM, Java 17 or later, and its only runtime dependency is the Kotlin standard library. Its Kotlin package is `io.publicprojects.al_jazair_al_raqm_al_tarifi_al_watani`, so it can be used alongside the other identifier packages of this family. It is usable from Java too: the companion functions are `@JvmStatic`.

## Quick start

```kotlin
import io.publicprojects.al_jazair_al_raqm_al_tarifi_al_watani.AlJazairAlRaqmAlTarifiAlWatani

// A well-formed value passes.
AlJazairAlRaqmAlTarifiAlWatani.validate("109001601234560012") // null
AlJazairAlRaqmAlTarifiAlWatani.isValid("109001601234560012") // true

// A malformed value fails with the rule it broke.
AlJazairAlRaqmAlTarifiAlWatani.validate("\u00a709001601234560012") // ErrorKind.CHARACTERS
```

## Tutorial

### 1. Validate what the user typed

```kotlin
import io.publicprojects.al_jazair_al_raqm_al_tarifi_al_watani.AlJazairAlRaqmAlTarifiAlWatani
import io.publicprojects.al_jazair_al_raqm_al_tarifi_al_watani.ErrorKind
import io.publicprojects.al_jazair_al_raqm_al_tarifi_al_watani.IdentifierException
import kotlin.test.*

val typed = "109001601234560012"
if (AlJazairAlRaqmAlTarifiAlWatani.validate(typed) == null) {
    // Accept the value.
}
assertTrue(AlJazairAlRaqmAlTarifiAlWatani.isValid(typed))
```

### 2. Tell the user what is wrong

```kotlin
import io.publicprojects.al_jazair_al_raqm_al_tarifi_al_watani.AlJazairAlRaqmAlTarifiAlWatani
import io.publicprojects.al_jazair_al_raqm_al_tarifi_al_watani.ErrorKind
import io.publicprojects.al_jazair_al_raqm_al_tarifi_al_watani.IdentifierException
import kotlin.test.*

fun message(error: ErrorKind): String = when (error) {
    ErrorKind.CHARACTERS -> "This number contains characters that are not allowed."
    ErrorKind.LENGTH -> "This number has the wrong number of characters."
    ErrorKind.CHECKSUM -> "This number looks mistyped: its check digit does not match."
    ErrorKind.DATE -> "The date of birth in this number is not a real date."
    ErrorKind.STRUCTURE -> "This number does not follow the issuing rules."
}

val error = AlJazairAlRaqmAlTarifiAlWatani.validate("\u00a709001601234560012")
assertEquals("This number contains characters that are not allowed.", error?.let { message(it) })
```

### 3. Keep the validated value

```kotlin
import io.publicprojects.al_jazair_al_raqm_al_tarifi_al_watani.AlJazairAlRaqmAlTarifiAlWatani
import io.publicprojects.al_jazair_al_raqm_al_tarifi_al_watani.ErrorKind
import io.publicprojects.al_jazair_al_raqm_al_tarifi_al_watani.IdentifierException
import kotlin.test.*

val id = AlJazairAlRaqmAlTarifiAlWatani.parse("109001601234560012")
assertEquals("109001601234560012", id.value)
assertEquals("stored 18 characters", "stored ${id.value.length} characters")
```

### 4. Normalize before storing

```kotlin
import io.publicprojects.al_jazair_al_raqm_al_tarifi_al_watani.AlJazairAlRaqmAlTarifiAlWatani
import io.publicprojects.al_jazair_al_raqm_al_tarifi_al_watani.ErrorKind
import io.publicprojects.al_jazair_al_raqm_al_tarifi_al_watani.IdentifierException
import kotlin.test.*

assertEquals("109001601234560012", AlJazairAlRaqmAlTarifiAlWatani.compact("109001601234560012"))
```

### 5. Check many values at once

```kotlin
import io.publicprojects.al_jazair_al_raqm_al_tarifi_al_watani.AlJazairAlRaqmAlTarifiAlWatani
import io.publicprojects.al_jazair_al_raqm_al_tarifi_al_watani.ErrorKind
import io.publicprojects.al_jazair_al_raqm_al_tarifi_al_watani.IdentifierException
import kotlin.test.*

val inputs = listOf("109001601234560012", "\u00a709001601234560012", "")
val accepted = inputs.filter { AlJazairAlRaqmAlTarifiAlWatani.isValid(it) }
assertEquals(listOf("109001601234560012"), accepted)

val problems = inputs.mapNotNull { AlJazairAlRaqmAlTarifiAlWatani.validate(it) }
assertEquals(2, problems.size)
```

### 6. Catch an invalid value

```kotlin
import io.publicprojects.al_jazair_al_raqm_al_tarifi_al_watani.AlJazairAlRaqmAlTarifiAlWatani
import io.publicprojects.al_jazair_al_raqm_al_tarifi_al_watani.ErrorKind
import io.publicprojects.al_jazair_al_raqm_al_tarifi_al_watani.IdentifierException
import kotlin.test.*

val thrown = assertFailsWith<IdentifierException> { AlJazairAlRaqmAlTarifiAlWatani.parse("\u00a709001601234560012") }
assertEquals(ErrorKind.CHARACTERS, thrown.kind)
assertNull(AlJazairAlRaqmAlTarifiAlWatani.parseOrNull("\u00a709001601234560012"))
```

## Examples

Every row below is a test in this package.

| Input | Result |
|---|---|
| `109001601234560012` | `null` |
| `10900160123456001` | `ErrorKind.LENGTH` |
| `§09001601234560012` | `ErrorKind.CHARACTERS` |

## Format

Eighteen digits under Executive Decree 23-316 of 2023. For a citizen: two flag digits (sex, the kind of birth record, birth in Algeria or abroad), the last three digits of the year the birth was registered, a four-digit commune code, the five-digit birth certificate number, a two-digit register series and a two-digit control key. Foreigners and legal persons use other layouts of the same length. The control-key algorithm is not published, so only the length and digits can be checked.

## Validation rules

Eighteen digits under Executive Decree 23-316 (2023): for a citizen, two flag digits, the last three digits of the year the birth was registered, a commune code, the birth certificate number, the register series and a two-digit control key. Foreigners and legal persons use other layouts of the same length, and the key algorithm is not published, so only the length and the digits are checked.

The rules run in order, and the first one broken is reported:

| Kind | Meaning for this identifier | Example input |
|---|---|---|
| `ErrorKind.CHARACTERS` | a character outside the identifier's alphabet, such as a letter where only digits belong, a lower-case letter, or a symbol | `§09001601234560012` |
| `ErrorKind.LENGTH` | too few or too many characters once separators are removed | `10900160123456001` |

Nothing is repaired: a value is never trimmed, padded, re-cased or guessed. A value that breaks a
rule is reported, so the person who typed it can correct it.

## API

| Item | Purpose |
|---|---|
| `AlJazairAlRaqmAlTarifiAlWatani.validate(value: String): ErrorKind?` | Check a value; on failure, name the rule it broke (`null` means valid). |
| `AlJazairAlRaqmAlTarifiAlWatani.isValid(value: String): Boolean` | Check a value when only yes or no matters. |
| `AlJazairAlRaqmAlTarifiAlWatani.compact(value: String): String` | The normalized form that is validated and stored. |
| `AlJazairAlRaqmAlTarifiAlWatani` | A validated value: `parse` (throws), `parseOrNull`, `value`, `toString`, `equals`, `hashCode`, `compareTo`. |
| `ErrorKind` | `CHARACTERS`, `LENGTH`, `CHECKSUM`, `DATE`, `STRUCTURE`; `description` gives a fixed description. |
| `IdentifierException` | Thrown by `parse`; `kind` names the rule. Extends `IllegalArgumentException`. |

Parameters are non-null `String`s; a Java caller passing null gets a `NullPointerException`, a programming error rather than invalid data. Full documentation is in the KDoc.

## Design

- **Specification first.** [spec/index.md](spec/index.md) is the contract. A change to a rule
  changes the spec, the code, the KDoc and the tests together.
- **Report, never repair.** Invalid input is reported, not corrected.
- **Total.** Validation returns for every string, including empty strings and any Unicode. A
  test feeds it multi-byte characters at every position.
- **Standalone.** No runtime dependencies, and no code shared with the other identifier
  packages in its family: it carries its own copy of every helper it uses.
- **Strict.** Compiled with all warnings as errors; `AlJazairAlRaqmAlTarifiAlWatani` is a final, immutable class (a plain class rather than a value class, so that Java callers see ordinary, unmangled method names).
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
mvn verify        # compile with all warnings (and -Wextra checks) as errors, then run the tests
```

## References

- [National identification number](https://en.wikipedia.org/wiki/National_identification_number)
- [Specification](spec/index.md)
- Lily Design System `al-jazair-al-raqm-al-tarifi-al-watani-input` and `al-jazair-al-raqm-al-tarifi-al-watani-view` components, whose documented format
  and validator this package follows.

## License

MIT, Apache-2.0, BSD-3-Clause, GPL-2.0-only, GPL-3.0-only, OGL-UK-3.0, CC-BY-SA-4.0; see [LICENSE.md](LICENSE.md).
