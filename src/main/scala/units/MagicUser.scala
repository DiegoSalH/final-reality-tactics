package cl.uchile.dcc
package units

/**
 * Represent a magical character capable of using mana
 */
trait MagicUser extends Character {

  /** Return the current mana points of this character */
  def mana: Int

  /**
   * Spends the given amount of mana.
   *
   * @param amount the amount of mana to spend
   */
  def spendMana(amount: Int): Unit

  /**
   * Restores the given amount of mana without exceeding maximum mana.
   *
   * @param amount the amount of mana to restore
   */
  def restoreMana(amount: Int): Unit
}
