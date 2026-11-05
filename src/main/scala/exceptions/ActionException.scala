package cl.uchile.dcc
package exceptions

/** Base exception for failures produced while performing game actions. */
class ActionException(message: String) extends Exception(message)