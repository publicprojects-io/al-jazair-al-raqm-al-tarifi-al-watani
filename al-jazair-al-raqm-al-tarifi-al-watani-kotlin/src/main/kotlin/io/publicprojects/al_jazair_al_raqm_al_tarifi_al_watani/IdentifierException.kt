package io.publicprojects.al_jazair_al_raqm_al_tarifi_al_watani

/**
 * Thrown by [AlJazairAlRaqmAlTarifiAlWatani.parse] for a value that [AlJazairAlRaqmAlTarifiAlWatani.validate] rejects. Its [kind] names the rule
 * broken and its message is that rule's [ErrorKind.description]; neither contains any part of the
 * input, so it is safe to log.
 *
 * @property kind The rule the value broke.
 */
class IdentifierException(val kind: ErrorKind) : IllegalArgumentException(kind.description)
