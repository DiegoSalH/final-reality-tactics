package cl.uchile.dcc
package exceptions

/**
 * Thrown when a defeated unit attempts to perform an action.
 *
 * @param message the description of the action failure
 */
class DeadUnitException(message:String) extends ActionException(message)
