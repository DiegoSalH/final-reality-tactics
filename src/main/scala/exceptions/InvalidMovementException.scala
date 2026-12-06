package cl.uchile.dcc
package exceptions

/**
 * Thrown when a unit attempts to move to an invalid destination.
 *
 * @param message the description of the movement failure
 */
class InvalidMovementException(message: String) extends ActionException(message)
