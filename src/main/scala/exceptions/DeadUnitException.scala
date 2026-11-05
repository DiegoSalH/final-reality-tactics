package cl.uchile.dcc
package exceptions

/** Thrown when a defeated unit attempts to perform an action. */
class DeadUnitException(message:String) extends ActionException(message)
