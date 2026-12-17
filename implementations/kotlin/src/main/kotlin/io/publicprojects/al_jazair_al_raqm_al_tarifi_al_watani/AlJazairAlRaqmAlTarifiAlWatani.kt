package io.publicprojects.al_jazair_al_raqm_al_tarifi_al_watani

/**
 * A National Identification Number (NIN) (Algeria) that has passed validate, held in its compact
 * form; its companion object holds the functions that validate one.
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
 * Nothing is repaired: a value is never trimmed to length, padded, re-cased or guessed. A value
 * that passes is well formed; it does not prove that the identifier was issued.
 *
 * The constructor is private: the only ways to make a value are [parse] and [parseOrNull], and
 * both validate first, so holding one proves the value is well formed. Equality uses the compact
 * form, so two spellings of the same identifier are equal. This is a plain class rather than a
 * value class so that Java callers see ordinary method names.
 *
 * This package is the Kotlin twin of the Rust crate `al-jazair-al-raqm-al-tarifi-al-watani`: same
 * rules, same error kinds, same worked examples. The contract is in `spec/index.md`.
 *
 * ```kotlin
 * AlJazairAlRaqmAlTarifiAlWatani.validate("109001601234560012") // null
 * AlJazairAlRaqmAlTarifiAlWatani.parse("109001601234560012").value // "109001601234560012"
 * ```
 *
 * @property value The identifier in its [compact] form.
 */
class AlJazairAlRaqmAlTarifiAlWatani private constructor(val value: String) : Comparable<AlJazairAlRaqmAlTarifiAlWatani> {
    /** True when both hold the same compact form. */
    override fun equals(other: Any?): Boolean = other is AlJazairAlRaqmAlTarifiAlWatani && value == other.value

    override fun hashCode(): Int = value.hashCode()

    /** Orders by the compact form. */
    override fun compareTo(other: AlJazairAlRaqmAlTarifiAlWatani): Int = value.compareTo(other.value)

    /** The [compact] form, without separators. */
    override fun toString(): String = value

    companion object {
        /**
         * Validates a National Identification Number (NIN) (Algeria). The value is first
         * reduced to its [compact] form; the rules then run in order and the first one broken is
         * returned. The errors this identifier can report, in that order:
         *
         * - [ErrorKind.CHARACTERS]: a character outside the identifier's alphabet, such as a letter
         *   where only digits belong, a lower-case letter, or a symbol.
         * - [ErrorKind.LENGTH]: too few or too many characters once separators are removed.
         *
         * @param value the identifier as typed or stored, with or without separators
         * @return null when every rule passes, otherwise the first rule broken. A passing value is
         *     well formed; it is not proof that the identifier was issued.
         */
        @JvmStatic
        fun validate(value: String): ErrorKind? =
            // Separators are removed first, then the identifier's own rules run on what remains.
            validateCompact(compactUnchecked(value))

        /**
         * True when [validate] accepts the identifier.
         *
         * @param value the identifier as typed or stored
         */
        @JvmStatic
        fun isValid(value: String): Boolean = validate(value) == null

        /**
         * The identifier with its separators (space, dot, dash, slash) removed; nothing else is
         * touched.
         *
         * [validate] calls this first, and [AlJazairAlRaqmAlTarifiAlWatani] stores its result. It
         * never fails on a string: validation, not normalization, decides whether a value is
         * acceptable. Applying it twice gives the same result as applying it once.
         *
         * @param value the identifier as typed or stored
         * @return the compact form
         */
        @JvmStatic
        fun compact(value: String): String = compactUnchecked(value)

        /**
         * Validates the identifier and keeps its [compact] form.
         *
         * @param value the identifier as typed or stored
         * @return the validated identifier
         * @throws IdentifierException naming the first rule broken
         */
        @JvmStatic
        fun parse(value: String): AlJazairAlRaqmAlTarifiAlWatani {
            validate(value)?.let { throw IdentifierException(it) }
            return AlJazairAlRaqmAlTarifiAlWatani(compactUnchecked(value))
        }

        /**
         * Like [parse], but returns null instead of throwing for an invalid value.
         *
         * @param value the identifier as typed or stored
         * @return the validated identifier, or null
         */
        @JvmStatic
        fun parseOrNull(value: String): AlJazairAlRaqmAlTarifiAlWatani? = if (isValid(value)) AlJazairAlRaqmAlTarifiAlWatani(compactUnchecked(value)) else null

        // -------------------------------------------------------------------------------------
        // The validator. It receives the compact form and applies the scheme's rules in order,
        // returning the first rule broken, or null when every rule passes. It returns exactly
        // what the Rust crate's validator returns for the same input.

        private fun validateCompact(s: String): ErrorKind? {
            // Format only: eighteen digits. The control key is not checked because its algorithm is
            // not published.
            return checkDigits(s, 18)
        }

        /** Separators removed; see [compact]. */
        private fun compactUnchecked(value: String): String = stripSeparators(value)
    }
}

// ---------------------------------------------------------------------------------------------
// Private helpers. Each identifier package carries its own copy of the helpers it uses, so the
// packages share no code and have no dependencies beyond the Kotlin standard library.

/** The identifier with its separators (space, dot, dash, slash) removed; nothing else is touched. */
private fun stripSeparators(value: String): String =
    value.filter { it != ' ' && it != '.' && it != '-' && it != '/' }

/** True when [s] is non-empty and every character is an ASCII digit. */
private fun isDigits(s: String): Boolean = s.isNotEmpty() && s.all { it in '0'..'9' }

/**
 * Every character a digit (else [ErrorKind.CHARACTERS]), and one of the allowed [lengths] (else
 * [ErrorKind.LENGTH]); null when both hold.
 */
private fun checkDigits(s: String, vararg lengths: Int): ErrorKind? = when {
    !isDigits(s) -> ErrorKind.CHARACTERS
    s.length in lengths -> null
    else -> ErrorKind.LENGTH
}
