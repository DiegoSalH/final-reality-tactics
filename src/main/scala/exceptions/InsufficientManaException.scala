package cl.uchile.dcc
package exceptions

/**
 * Thrown when a magical character does not have enough mana to cast a spell.
 *
 * @param message the description of the mana requirement failure
 */
class InsufficientManaException(message:String) extends ActionException(message)
