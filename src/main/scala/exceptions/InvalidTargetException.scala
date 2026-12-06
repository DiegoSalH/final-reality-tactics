package cl.uchile.dcc
package exceptions

/**
 * Thrown when an action is used on an incompatible target.
 *
 * @param message the description of the target incompatibility
 */
class InvalidTargetException(message: String) extends ActionException(message)