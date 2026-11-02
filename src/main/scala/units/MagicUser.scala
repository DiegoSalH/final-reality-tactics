package cl.uchile.dcc
package units

/**
 * Represent a magical character capable of using mana
 */
trait MagicUser extends Character {

  /** Return the current mana points of this character */
  def mana: Int

  def spendMana(amount: Int): Unit

  def restoreMana(amount: Int): Unit
}
