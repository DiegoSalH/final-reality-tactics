package cl.uchile.dcc
package exceptions

/**
 * Base exception for failures produced while performing game actions.
 *
 * @param message the description of the action failure
 */
class ActionException(message: String) extends Exception(message)