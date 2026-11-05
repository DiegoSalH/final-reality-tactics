package cl.uchile.dcc
package exceptions

/** Thrown when an action is used on an incompatible target. */
class InvalidTargetException(message: String) extends ActionException(message)