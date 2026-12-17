---
title: "Test vectors: National Identification Number (NIN) (Algeria)"
identifier: al-jazair-al-raqm-al-tarifi-al-watani
version: 0.1.0
status: accepted
---

# Test vectors: National Identification Number (NIN) (Algeria)

Every row is a test that an implementation MUST pass ([REQ-30](requirements.md#req-30),
[REQ-31](requirements.md#req-31)). The same vectors are in
[test-vectors.json](../test-vectors.json). Each comes from the reference implementation's
documentation and tests and is checked against it. Inputs are shown in backticks;
"(empty string)" is the empty string, and `\|` stands for a vertical bar.

## Worked examples

`Expected` is `Ok` (valid) or the error kind `validate(input)` reports. `Compact form` is
`compact(input)`.

| ID | Input | Expected | Compact form |
|---|---|---|---|
| <a id="tv-1"></a>TV-1 | `109001601234560012` | `Ok` | `109001601234560012` |
| <a id="tv-2"></a>TV-2 | `10900160123456001` | `Length` | `10900160123456001` |
| <a id="tv-3"></a>TV-3 | `§09001601234560012` | `Characters` | `§09001601234560012` |

## Compact examples

| ID | Input | `compact(input)` |
|---|---|---|
| <a id="cv-1"></a>CV-1 | `109001601234560012` | `109001601234560012` |
