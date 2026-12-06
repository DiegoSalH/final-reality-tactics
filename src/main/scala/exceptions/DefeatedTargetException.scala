package cl.uchile.dcc
package exceptions

/**
 * Thrown when an action targets a defeated unit.
 *
 * @param message the description of the action failure
 */
class DefeatedTargetException(message:String) extends ActionException(message)
