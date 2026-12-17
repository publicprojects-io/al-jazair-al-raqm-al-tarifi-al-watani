/**
 * # National Identification Number (NIN) — Algeria
 *
 * Validate the National Identification Number (NIN) of Algeria (الرقم التعريفي الوطني الوحيد /
 * Numéro d'identification national (NIN)).
 *
 * Eighteen digits under Executive Decree 23-316 of 2023. For a citizen: two flag digits (sex, the
 * kind of birth record, birth in Algeria or abroad), the last three digits of the year the birth
 * was registered, a four-digit commune code, the five-digit birth certificate number, a two-digit
 * register series and a two-digit control key. Foreigners and legal persons use other layouts of
 * the same length. The control-key algorithm is not published, so only the length and digits can be
 * checked.
 *
 * **Where to find it:** Printed on the Algerian biometric national identity card and passport, and
 * on the birth certificate extract (extrait d'acte de naissance, form 12S).
 *
 * | | |
 * |---|---|
 * | Country | Algeria (الجزائر (al-Jazāʾir)), ISO 3166 code `DZ` |
 * | Identifier | National Identification Number (NIN) |
 * | Native name | الرقم التعريفي الوطني الوحيد / Numéro d'identification national (NIN) |
 * | Check digit | none published; format rules only |
 *
 * ## Format
 *
 * Eighteen digits under Executive Decree 23-316 of 2023. For a citizen: two flag digits (sex, the
 * kind of birth record, birth in Algeria or abroad), the last three digits of the year the birth
 * was registered, a four-digit commune code, the five-digit birth certificate number, a two-digit
 * register series and a two-digit control key. Foreigners and legal persons use other layouts of
 * the same length. The control-key algorithm is not published, so only the length and digits can be
 * checked.
 *
 * ## Validation rules
 *
 * Eighteen digits under Executive Decree 23-316 (2023): for a citizen, two flag digits, the last
 * three digits of the year the birth was registered, a commune code, the birth certificate number,
 * the register series and a two-digit control key. Foreigners and legal persons use other layouts
 * of the same length, and the key algorithm is not published, so only the length and the digits are
 * checked.
 *
 * The rules are tried in order and the first one broken is reported:
 *
 * - `"Characters"`: a character outside the identifier's alphabet, such as a letter where only digits belong, a lower-case letter, or a symbol.
 * - `"Length"`: too few or too many characters once separators are removed.
 *
 * Nothing is repaired: a value is never trimmed to length, padded, re-cased or guessed. A value
 * that passes is well formed; it does not prove that the identifier was issued.
 *
 * ## Example
 *
 * ```js
 * import { validate, AlJazairAlRaqmAlTarifiAlWatani } from "@publicprojects/al-jazair-al-raqm-al-tarifi-al-watani-with-javascript";
 *
 * validate("109001601234560012"); // { valid: true }
 * AlJazairAlRaqmAlTarifiAlWatani.parse("109001601234560012").value; // "109001601234560012"
 * ```
 *
 * This package is the JavaScript twin of the Rust crate `al-jazair-al-raqm-al-tarifi-al-watani`:
 * same rules, same error
 * kinds, same worked examples. The contract is in `spec/index.md`.
 *
 * @packageDocumentation
 */

/**
 * The rule an identifier broke. The kinds are the same in every identifier package of this
 * family, and match the Rust crates' `Error` variants.
 */
export type ErrorKind = "Characters" | "Length" | "Checksum" | "Date" | "Structure";

/** The result of {@link validate}: valid, or invalid with the first rule broken. */
export type ValidationResult =
    | { readonly valid: true }
    | { readonly valid: false; readonly error: ErrorKind };

/**
 * A short lower-case description of each {@link ErrorKind}, the same text as the Rust crate's
 * `Display`. It never contains any part of the input.
 */
export declare const ERROR_MESSAGES: {
    readonly Characters: "characters that cannot appear in this identifier";
    readonly Length: "the wrong number of characters";
    readonly Checksum: "the check digit or check letter does not match";
    readonly Date: "an embedded date that is not a real calendar date";
    readonly Structure: "a structural rule of the scheme is broken";
};

/**
 * Thrown by {@link AlJazairAlRaqmAlTarifiAlWatani.parse} for a value that {@link validate} rejects. Its `kind` names
 * the rule broken and its `message` is {@link ERROR_MESSAGES}`[kind]`; neither contains any
 * part of the input, so it is safe to log.
 */
export declare class IdentifierError extends Error {
    /** The rule the value broke. */
    readonly kind: ErrorKind;
    /** @param kind - The rule the value broke. */
    constructor(kind: ErrorKind);
}

/**
 * Validates a National Identification Number (NIN) (Algeria): `{ valid: true }`, or
 * `{ valid: false, error }` naming the first rule broken.
 *
 * @param value - The identifier as typed or stored, with or without separators.
 * @throws TypeError when `value` is not a string.
 *
 * @example
 * ```ts
 * validate("109001601234560012"); // { valid: true }
 * validate("§09001601234560012"); // { valid: false, error: "Characters" }
 * ```
 */
export declare function validate(value: string): ValidationResult;

/**
 * True when {@link validate} accepts the identifier.
 *
 * @param value - The identifier as typed or stored.
 * @throws TypeError when `value` is not a string.
 */
export declare function isValid(value: string): boolean;

/**
 * The identifier with its separators (space, dot, dash, slash) removed; nothing else is touched.
 *
 * @param value - The identifier as typed or stored.
 * @throws TypeError when `value` is not a string.
 *
 * @example
 * ```ts
 * compact("109001601234560012"); // "109001601234560012"
 * ```
 */
export declare function compact(value: string): string;

/**
 * A National Identification Number (NIN) (Algeria) that has passed {@link validate}, held in its
 * {@link compact} form. Make one with {@link AlJazairAlRaqmAlTarifiAlWatani.parse} or {@link AlJazairAlRaqmAlTarifiAlWatani.tryParse}.
 */
export declare class AlJazairAlRaqmAlTarifiAlWatani {
    #private;
    private constructor();
    /**
     * Validates the identifier and keeps its {@link compact} form.
     *
     * @throws {@link IdentifierError} naming the first rule broken.
     * @throws TypeError when `value` is not a string.
     */
    static parse(value: string): AlJazairAlRaqmAlTarifiAlWatani;
    /**
     * Like {@link AlJazairAlRaqmAlTarifiAlWatani.parse}, but returns `undefined` instead of throwing for an
     * invalid value.
     *
     * @throws TypeError when `value` is not a string.
     */
    static tryParse(value: string): AlJazairAlRaqmAlTarifiAlWatani | undefined;
    /** The identifier in its {@link compact} form. */
    get value(): string;
    /** True when both hold the same identifier (compared in {@link compact} form). */
    equals(other: unknown): boolean;
    /** The {@link compact} form, without separators. */
    toString(): string;
    /** The {@link compact} form, so `JSON.stringify` writes the identifier as a string. */
    toJSON(): string;
}
