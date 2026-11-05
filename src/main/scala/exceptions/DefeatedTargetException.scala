package cl.uchile.dcc
package exceptions

/** Thrown when an action targets a defeated unit. */
class DefeatedTargetException(message:String) extends ActionException(message)
