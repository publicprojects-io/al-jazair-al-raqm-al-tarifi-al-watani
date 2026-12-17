# al-jazair-al-raqm-al-tarifi-al-watani-with-go

Validate the **National Identification Number (NIN)** of **Algeria** — الرقم التعريفي الوطني الوحيد / Numéro d'identification national (NIN) (الجزائر (al-Jazāʾir)) — in Go.

- No runtime dependencies.
- One function to check a value, one type to carry a checked value.
- Every error names the rule that failed.
- Rules and worked examples are written down in a [specification](spec/index.md).
- The Go twin of the Rust crate [`al-jazair-al-raqm-al-tarifi-al-watani`](https://github.com/publicprojects-io/al-jazair-al-raqm-al-tarifi-al-watani/tree/main/implementations/rust): same rules, same results.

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
go get github.com/publicprojects-io/al-jazair-al-raqm-al-tarifi-al-watani/implementations/go
```

The module needs Go 1.22 or later. Import it as `al_jazair_al_raqm_al_tarifi_al_watani "github.com/publicprojects-io/al-jazair-al-raqm-al-tarifi-al-watani/implementations/go"`.

## Quick start

```go
// A well-formed value passes.
al_jazair_al_raqm_al_tarifi_al_watani.Validate("109001601234560012") // nil
al_jazair_al_raqm_al_tarifi_al_watani.IsValid("109001601234560012") // true

// A malformed value fails with the rule it broke.
errors.Is(al_jazair_al_raqm_al_tarifi_al_watani.Validate("§09001601234560012"), al_jazair_al_raqm_al_tarifi_al_watani.Characters) // true
```

## Tutorial

### 1. Validate what the user typed

```go
package main

import (
	"fmt"

	al_jazair_al_raqm_al_tarifi_al_watani "github.com/publicprojects-io/al-jazair-al-raqm-al-tarifi-al-watani/implementations/go"
)

func main() {
	typed := "109001601234560012"
	if err := al_jazair_al_raqm_al_tarifi_al_watani.Validate(typed); err == nil {
		// Accept the value.
		fmt.Println("accepted")
	}
	// Output:
	// accepted
}
```

### 2. Tell the user what is wrong

```go
package main

import (
	"errors"
	"fmt"

	al_jazair_al_raqm_al_tarifi_al_watani "github.com/publicprojects-io/al-jazair-al-raqm-al-tarifi-al-watani/implementations/go"
)

func main() {
	message := func(err error) string {
		switch {
		case errors.Is(err, al_jazair_al_raqm_al_tarifi_al_watani.Characters):
			return "This number contains characters that are not allowed."
		case errors.Is(err, al_jazair_al_raqm_al_tarifi_al_watani.Length):
			return "This number has the wrong number of characters."
		case errors.Is(err, al_jazair_al_raqm_al_tarifi_al_watani.Checksum):
			return "This number looks mistyped: its check digit does not match."
		case errors.Is(err, al_jazair_al_raqm_al_tarifi_al_watani.Date):
			return "The date of birth in this number is not a real date."
		case errors.Is(err, al_jazair_al_raqm_al_tarifi_al_watani.Structure):
			return "This number does not follow the issuing rules."
		}
		return "This number is not valid."
	}

	fmt.Println(message(al_jazair_al_raqm_al_tarifi_al_watani.Validate("§09001601234560012")))
	// Output:
	// This number contains characters that are not allowed.
}
```

### 3. Keep the validated value

```go
package main

import (
	"fmt"

	al_jazair_al_raqm_al_tarifi_al_watani "github.com/publicprojects-io/al-jazair-al-raqm-al-tarifi-al-watani/implementations/go"
)

func main() {
	id, err := al_jazair_al_raqm_al_tarifi_al_watani.Parse("109001601234560012")
	if err != nil {
		panic(err)
	}
	fmt.Println(id)
	fmt.Printf("stored %d characters\n", len(id.String()))
	// Output:
	// 109001601234560012
	// stored 18 characters
}
```

### 4. Normalize before storing

```go
package main

import (
	"fmt"

	al_jazair_al_raqm_al_tarifi_al_watani "github.com/publicprojects-io/al-jazair-al-raqm-al-tarifi-al-watani/implementations/go"
)

func main() {
	fmt.Println(al_jazair_al_raqm_al_tarifi_al_watani.Compact("109001601234560012"))
	// Output:
	// 109001601234560012
}
```

### 5. Check many values at once

```go
package main

import (
	"fmt"

	al_jazair_al_raqm_al_tarifi_al_watani "github.com/publicprojects-io/al-jazair-al-raqm-al-tarifi-al-watani/implementations/go"
)

func main() {
	inputs := []string{"109001601234560012", "§09001601234560012", ""}
	var accepted []string
	problems := 0
	for _, value := range inputs {
		if al_jazair_al_raqm_al_tarifi_al_watani.IsValid(value) {
			accepted = append(accepted, value)
		} else {
			problems++
		}
	}
	fmt.Println(len(accepted), problems)
	// Output:
	// 1 2
}
```

### 6. Catch an invalid value

```go
package main

import (
	"errors"
	"fmt"

	al_jazair_al_raqm_al_tarifi_al_watani "github.com/publicprojects-io/al-jazair-al-raqm-al-tarifi-al-watani/implementations/go"
)

func main() {
	_, err := al_jazair_al_raqm_al_tarifi_al_watani.Parse("§09001601234560012")
	var kind al_jazair_al_raqm_al_tarifi_al_watani.ErrorKind
	fmt.Println(errors.As(err, &kind), kind == al_jazair_al_raqm_al_tarifi_al_watani.Characters)
	fmt.Println(err)
	// Output:
	// true true
	// characters that cannot appear in this identifier
}
```

## Examples

Every row below is a test in this package.

| Input | Result |
|---|---|
| `109001601234560012` | `nil` |
| `10900160123456001` | `al_jazair_al_raqm_al_tarifi_al_watani.Length` |
| `§09001601234560012` | `al_jazair_al_raqm_al_tarifi_al_watani.Characters` |

## Format

Eighteen digits under Executive Decree 23-316 of 2023. For a citizen: two flag digits (sex, the kind of birth record, birth in Algeria or abroad), the last three digits of the year the birth was registered, a four-digit commune code, the five-digit birth certificate number, a two-digit register series and a two-digit control key. Foreigners and legal persons use other layouts of the same length. The control-key algorithm is not published, so only the length and digits can be checked.

## Validation rules

Eighteen digits under Executive Decree 23-316 (2023): for a citizen, two flag digits, the last three digits of the year the birth was registered, a commune code, the birth certificate number, the register series and a two-digit control key. Foreigners and legal persons use other layouts of the same length, and the key algorithm is not published, so only the length and the digits are checked.

The rules run in order, and the first one broken is reported:

| Kind | Meaning for this identifier | Example input |
|---|---|---|
| `Characters` | a character outside the identifier's alphabet, such as a letter where only digits belong, a lower-case letter, or a symbol | `§09001601234560012` |
| `Length` | too few or too many characters once separators are removed | `10900160123456001` |

Nothing is repaired: a value is never trimmed, padded, re-cased or guessed. A value that breaks a
rule is reported, so the person who typed it can correct it.

## API

| Item | Purpose |
|---|---|
| `Validate(value string) error` | Check a value; on failure, return the `ErrorKind` of the rule it broke. |
| `IsValid(value string) bool` | Check a value when only yes or no matters. |
| `Compact(value string) string` | The normalized form that is validated and stored. |
| `AlJazairAlRaqmAlTarifiAlWatani` | A validated value: `Parse` (returns an error), `String`, `MarshalText`, `UnmarshalText`; comparable with `==`. |
| `ErrorKind` | `Characters`, `Length`, `Checksum`, `Date`, `Structure`; implements `error`, so `errors.Is` and `errors.As` work. |

Every exported function is total over strings: none panics. Full documentation is in the Go doc comments (`go doc`).

## Design

- **Specification first.** [spec/index.md](spec/index.md) is the contract. A change to a rule
  changes the spec, the code, the Go doc comments and the tests together.
- **Report, never repair.** Invalid input is reported, not corrected.
- **Total.** Validation returns for every string, including empty strings and any Unicode. A
  test feeds it multi-byte characters at every position.
- **Standalone.** No runtime dependencies, and no code shared with the other identifier
  packages in its family: it carries its own copy of every helper it uses.
- **Strict.** `go vet` clean; byte-level ASCII tests, as the Rust crate's.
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
go test ./...   # unit tests, worked examples and the README examples
go vet ./...
```

## References

- [National identification number](https://en.wikipedia.org/wiki/National_identification_number)
- [Specification](spec/index.md)
- Lily Design System `al-jazair-al-raqm-al-tarifi-al-watani-input` and `al-jazair-al-raqm-al-tarifi-al-watani-view` components, whose documented format
  and validator this package follows.

## License

MIT, Apache-2.0, BSD-3-Clause, GPL-2.0-only, GPL-3.0-only, OGL-UK-3.0, CC-BY-SA-4.0; see [LICENSE.md](LICENSE.md).
