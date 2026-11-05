package cl.uchile.dcc
package exceptions

/** Thrown when a unit attempts to move to an invalid destination. */
class InvalidMovementException(message: String) extends ActionException(message)
