// The README's code examples, run as tests so that the README cannot drift from the code.
// Generated from the same snippets as the README.
package io.publicprojects.al_jazair_al_raqm_al_tarifi_al_watani

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNull
import kotlin.test.assertTrue

class ReadmeTest {
    /** README: 1. Validate what the user typed */
    @Test
    fun tutorial1() {
        val typed = "109001601234560012"
        if (AlJazairAlRaqmAlTarifiAlWatani.validate(typed) == null) {
            // Accept the value.
        }
        assertTrue(AlJazairAlRaqmAlTarifiAlWatani.isValid(typed))
    }

    /** README: 2. Tell the user what is wrong */
    @Test
    fun tutorial2() {
        fun message(error: ErrorKind): String = when (error) {
            ErrorKind.CHARACTERS -> "This number contains characters that are not allowed."
            ErrorKind.LENGTH -> "This number has the wrong number of characters."
            ErrorKind.CHECKSUM -> "This number looks mistyped: its check digit does not match."
            ErrorKind.DATE -> "The date of birth in this number is not a real date."
            ErrorKind.STRUCTURE -> "This number does not follow the issuing rules."
        }

        val error = AlJazairAlRaqmAlTarifiAlWatani.validate("\u00a709001601234560012")
        assertEquals("This number contains characters that are not allowed.", error?.let { message(it) })
    }

    /** README: 3. Keep the validated value */
    @Test
    fun tutorial3() {
        val id = AlJazairAlRaqmAlTarifiAlWatani.parse("109001601234560012")
        assertEquals("109001601234560012", id.value)
        assertEquals("stored 18 characters", "stored ${id.value.length} characters")
    }

    /** README: 4. Normalize before storing */
    @Test
    fun tutorial4() {
        assertEquals("109001601234560012", AlJazairAlRaqmAlTarifiAlWatani.compact("109001601234560012"))
    }

    /** README: 5. Check many values at once */
    @Test
    fun tutorial5() {
        val inputs = listOf("109001601234560012", "\u00a709001601234560012", "")
        val accepted = inputs.filter { AlJazairAlRaqmAlTarifiAlWatani.isValid(it) }
        assertEquals(listOf("109001601234560012"), accepted)

        val problems = inputs.mapNotNull { AlJazairAlRaqmAlTarifiAlWatani.validate(it) }
        assertEquals(2, problems.size)
    }

    /** README: 6. Catch an invalid value */
    @Test
    fun tutorial6() {
        val thrown = assertFailsWith<IdentifierException> { AlJazairAlRaqmAlTarifiAlWatani.parse("\u00a709001601234560012") }
        assertEquals(ErrorKind.CHARACTERS, thrown.kind)
        assertNull(AlJazairAlRaqmAlTarifiAlWatani.parseOrNull("\u00a709001601234560012"))
    }
}
