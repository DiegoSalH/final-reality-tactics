package cl.uchile.dcc
package exceptions

/** Thrown when a weapon requirement or compatibility restriction is violated. */
class InvalidWeaponException(message: String) extends ActionException(message)
