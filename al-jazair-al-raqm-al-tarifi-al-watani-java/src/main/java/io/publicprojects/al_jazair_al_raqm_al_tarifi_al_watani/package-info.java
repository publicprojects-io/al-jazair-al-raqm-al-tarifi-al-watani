/**
 * Validate the National Identification Number (NIN) of Algeria (الرقم التعريفي الوطني الوحيد / Numéro d'identification national (NIN)).
 *
 * <p>Eighteen digits under Executive Decree 23-316 of 2023. For a citizen: two flag digits (sex, the
 * kind of birth record, birth in Algeria or abroad), the last three digits of the year the birth
 * was registered, a four-digit commune code, the five-digit birth certificate number, a two-digit
 * register series and a two-digit control key. Foreigners and legal persons use other layouts of
 * the same length. The control-key algorithm is not published, so only the length and digits can be
 * checked.
 *
 * <p>Eighteen digits under Executive Decree 23-316 (2023): for a citizen, two flag digits, the last
 * three digits of the year the birth was registered, a commune code, the birth certificate number,
 * the register series and a two-digit control key. Foreigners and legal persons use other layouts
 * of the same length, and the key algorithm is not published, so only the length and the digits are
 * checked.
 *
 * <p>The rules are tried in order and the first one broken is reported:
 *
 * <ul>
 *   <li>{@link ErrorKind#CHARACTERS}: a character outside the identifier's alphabet, such as a letter where only digits belong, a lower-case letter, or a symbol.</li>
 *   <li>{@link ErrorKind#LENGTH}: too few or too many characters once separators are removed.</li>
 * </ul>
 *
 * <p>Nothing is repaired: a value is never trimmed to length, padded, re-cased or guessed. A
 * value that passes is well formed; it does not prove that the identifier was issued.
 *
 * <p>This package is the Java twin of the Rust crate {@code al-jazair-al-raqm-al-tarifi-al-watani}: same rules, same error
 * kinds, same worked examples. The contract is in {@code spec/index.md}.
 */
package io.publicprojects.al_jazair_al_raqm_al_tarifi_al_watani;
