/**
 * @file al_jazair_al_raqm_al_tarifi_al_watani.h
 * @brief Validate the National Identification Number (NIN) of Algeria (الرقم التعريفي الوطني الوحيد
 *     / Numéro d'identification national (NIN)).
 *
 * Eighteen digits under Executive Decree 23-316 of 2023. For a citizen: two flag digits (sex, the
 * kind of birth record, birth in Algeria or abroad), the last three digits of the year the birth
 * was registered, a four-digit commune code, the five-digit birth certificate number, a two-digit
 * register series and a two-digit control key. Foreigners and legal persons use other layouts of
 * the same length. The control-key algorithm is not published, so only the length and digits can be
 * checked.
 *
 * Eighteen digits under Executive Decree 23-316 (2023): for a citizen, two flag digits, the last
 * three digits of the year the birth was registered, a commune code, the birth certificate number,
 * the register series and a two-digit control key. Foreigners and legal persons use other layouts
 * of the same length, and the key algorithm is not published, so only the length and the digits are
 * checked.
 *
 * The rules are tried in order and the first one broken is reported:
 *
 * - AL_JAZAIR_AL_RAQM_AL_TARIFI_AL_WATANI_CHARACTERS: a character outside the identifier's
 *   alphabet, such as a letter where only digits belong, a lower-case letter, or a symbol.
 * - AL_JAZAIR_AL_RAQM_AL_TARIFI_AL_WATANI_LENGTH: too few or too many characters once separators
 *   are removed.
 *
 * Nothing is repaired: a value is never trimmed to length, padded, re-cased or guessed. A value
 * that passes is well formed; it does not prove that the identifier was issued.
 *
 * Strings are NUL-terminated and read as bytes (UTF-8), exactly as the Rust crate reads its
 * &str. Every function is total: it returns for any string of any length and any bytes, never
 * reads or writes out of bounds, and keeps no state, so it is safe to call from any thread.
 *
 * This library is the C twin of the Rust crate al-jazair-al-raqm-al-tarifi-al-watani: same rules,
 * same error kinds, same worked examples. The contract is in spec/index.md.
 */
#ifndef AL_JAZAIR_AL_RAQM_AL_TARIFI_AL_WATANI_H
#define AL_JAZAIR_AL_RAQM_AL_TARIFI_AL_WATANI_H

#include <stdbool.h>
#include <stddef.h>

#ifdef __cplusplus
extern "C" {
#endif

/**
 * The result of validation: AL_JAZAIR_AL_RAQM_AL_TARIFI_AL_WATANI_OK, or why the identifier failed
 * (which rule it broke).
 *
 * The error kinds are the same in every identifier library of this family, and match the Rust
 * crates' Error variants. Describe one with al_jazair_al_raqm_al_tarifi_al_watani_describe(); the
 * description never contains any part of the input, so it is safe to log.
 */
typedef enum al_jazair_al_raqm_al_tarifi_al_watani_result {
    /** Every rule passes: the value is well formed. */
    AL_JAZAIR_AL_RAQM_AL_TARIFI_AL_WATANI_OK = 0,
    /**
     * Characters: Characters that cannot appear in this identifier. For this identifier: a
     * character outside the identifier's alphabet, such as a letter where only digits belong, a
     * lower-case letter, or a symbol.
     */
    AL_JAZAIR_AL_RAQM_AL_TARIFI_AL_WATANI_CHARACTERS = 1,
    /**
     * Length: The wrong number of characters. For this identifier: too few or too many characters
     * once separators are removed.
     */
    AL_JAZAIR_AL_RAQM_AL_TARIFI_AL_WATANI_LENGTH = 2,
    /**
     * Checksum: The check digit or check letter does not match. Never reported by this identifier;
     * it exists so that every identifier package has the same error kinds.
     */
    AL_JAZAIR_AL_RAQM_AL_TARIFI_AL_WATANI_CHECKSUM = 3,
    /**
     * Date: An embedded date of birth that is not a real calendar date. Never reported by this
     * identifier; it exists so that every identifier package has the same error kinds.
     */
    AL_JAZAIR_AL_RAQM_AL_TARIFI_AL_WATANI_DATE = 4,
    /**
     * Structure: Another structural rule of the scheme (an unassigned prefix, a reserved block, an
     * impossible serial). Never reported by this identifier; it exists so that every identifier
     * package has the same error kinds.
     */
    AL_JAZAIR_AL_RAQM_AL_TARIFI_AL_WATANI_STRUCTURE = 5,
} al_jazair_al_raqm_al_tarifi_al_watani_result;

/**
 * The size of al_jazair_al_raqm_al_tarifi_al_watani_value::compact: longer than the compact form of
 * any valid value.
 */
#define AL_JAZAIR_AL_RAQM_AL_TARIFI_AL_WATANI_VALUE_CAPACITY 64

/**
 * A National Identification Number (NIN) (Algeria) that has passed
 * al_jazair_al_raqm_al_tarifi_al_watani_validate(), held in its compact form. Make one with
 * al_jazair_al_raqm_al_tarifi_al_watani_parse(); two spellings of one identifier give equal compact
 * strings (compare them with strcmp).
 */
typedef struct al_jazair_al_raqm_al_tarifi_al_watani_value {
    /** The compact form, NUL-terminated. */
    char compact[AL_JAZAIR_AL_RAQM_AL_TARIFI_AL_WATANI_VALUE_CAPACITY];
} al_jazair_al_raqm_al_tarifi_al_watani_value;

/**
 * Validates a National Identification Number (NIN) (Algeria). The value is first reduced to its
 * compact form (see al_jazair_al_raqm_al_tarifi_al_watani_compact()); the rules then run in order
 * and the first one broken is returned. A passing value is well formed; it is not proof that the
 * identifier was issued.
 *
 * @param value A NUL-terminated string, read as UTF-8 bytes. NULL is rejected as
 *              AL_JAZAIR_AL_RAQM_AL_TARIFI_AL_WATANI_CHARACTERS.
 * @return AL_JAZAIR_AL_RAQM_AL_TARIFI_AL_WATANI_OK when every rule passes, otherwise the kind of
 *     the first rule broken.
 */
al_jazair_al_raqm_al_tarifi_al_watani_result al_jazair_al_raqm_al_tarifi_al_watani_validate(const char *value);

/**
 * True when al_jazair_al_raqm_al_tarifi_al_watani_validate() returns
 * AL_JAZAIR_AL_RAQM_AL_TARIFI_AL_WATANI_OK.
 *
 * @param value A NUL-terminated string, or NULL (which is not valid).
 */
bool al_jazair_al_raqm_al_tarifi_al_watani_is_valid(const char *value);

/**
 * As al_jazair_al_raqm_al_tarifi_al_watani_validate(), for a string given by its bytes and length
 * rather than NUL-terminated, so
 * it may contain NUL bytes (which no identifier allows).
 *
 * @param value  The bytes of the string; NULL is rejected as
 *               AL_JAZAIR_AL_RAQM_AL_TARIFI_AL_WATANI_CHARACTERS.
 * @param length The number of bytes.
 */
al_jazair_al_raqm_al_tarifi_al_watani_result al_jazair_al_raqm_al_tarifi_al_watani_validate_n(const char *value, size_t length);

/**
 * True when al_jazair_al_raqm_al_tarifi_al_watani_validate_n() returns
 * AL_JAZAIR_AL_RAQM_AL_TARIFI_AL_WATANI_OK.
 *
 * @param value  The bytes of the string, or NULL (which is not valid).
 * @param length The number of bytes.
 */
bool al_jazair_al_raqm_al_tarifi_al_watani_is_valid_n(const char *value, size_t length);

/**
 * Writes the form that is validated and stored. The identifier with its separators (space, dot,
 * dash, slash) removed; nothing else is touched. It never fails: validation, not normalization,
 * decides whether a value is acceptable. Applying it twice gives the same result as applying it
 * once.
 *
 * It behaves like snprintf: it returns the length of the whole compact form (without the NUL)
 * and, when out_size is not zero, writes as much of it as fits in out_size - 1 bytes followed by
 * a NUL. The result was cut short exactly when the return value is out_size or more; a cut may
 * fall inside a multi-byte character. Nothing is written when out_size is zero.
 *
 * @param value    A NUL-terminated string; NULL compacts to the empty string.
 * @param out      The buffer to write to; may be NULL (nothing is written).
 * @param out_size The size of out in bytes.
 * @return The length of the compact form, which may be more than out_size - 1.
 */
size_t al_jazair_al_raqm_al_tarifi_al_watani_compact(const char *value, char *out, size_t out_size);

/**
 * As al_jazair_al_raqm_al_tarifi_al_watani_compact(), for a string given by its bytes and length
 * rather than NUL-terminated. A NUL
 * byte in the value is kept in the compact form like any other non-separator byte, so use the
 * returned length rather than strlen on the result.
 *
 * @param value    The bytes of the string; NULL compacts to the empty string.
 * @param length   The number of bytes.
 * @param out      The buffer to write to; may be NULL (nothing is written).
 * @param out_size The size of out in bytes.
 * @return The length of the compact form, which may be more than out_size - 1.
 */
size_t al_jazair_al_raqm_al_tarifi_al_watani_compact_n(const char *value, size_t length, char *out, size_t out_size);

/**
 * Validates the value as al_jazair_al_raqm_al_tarifi_al_watani_validate() does and, when it is
 * valid, keeps its compact form.
 *
 * @param value A NUL-terminated string, or NULL (rejected as
 *              AL_JAZAIR_AL_RAQM_AL_TARIFI_AL_WATANI_CHARACTERS).
 * @param out   Receives the compact form when the result is
 *              AL_JAZAIR_AL_RAQM_AL_TARIFI_AL_WATANI_OK, and the empty string
 *              otherwise; NULL is rejected as AL_JAZAIR_AL_RAQM_AL_TARIFI_AL_WATANI_CHARACTERS.
 * @return The same result as al_jazair_al_raqm_al_tarifi_al_watani_validate().
 */
al_jazair_al_raqm_al_tarifi_al_watani_result al_jazair_al_raqm_al_tarifi_al_watani_parse(const char *value, al_jazair_al_raqm_al_tarifi_al_watani_value *out);

/**
 * A short lower-case description of a result, the same text as the Rust crate's Display for
 * the matching Error (and "valid" for AL_JAZAIR_AL_RAQM_AL_TARIFI_AL_WATANI_OK). It never contains
 * any part of the input.
 *
 * @param result A al_jazair_al_raqm_al_tarifi_al_watani_result value.
 * @return A static string; "unknown result" for a value outside the enum.
 */
const char *al_jazair_al_raqm_al_tarifi_al_watani_describe(al_jazair_al_raqm_al_tarifi_al_watani_result result);

#ifdef __cplusplus
}
#endif

#endif /* AL_JAZAIR_AL_RAQM_AL_TARIFI_AL_WATANI_H */
