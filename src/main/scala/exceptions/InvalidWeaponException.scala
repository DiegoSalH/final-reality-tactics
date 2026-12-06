package cl.uchile.dcc
package exceptions

/**
 * Thrown when a weapon requirement or compatibility restriction is violated.
 *
 * @param message the description of the weapon-related failure
 */
class InvalidWeaponException(message: String) extends ActionException(message)
