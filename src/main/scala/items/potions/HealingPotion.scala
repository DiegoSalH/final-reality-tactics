package cl.uchile.dcc
package items.potions

import actions.Source

/**
 * Represent a healing potion in the game
 *
 *
 * @param name the name of the potion
 */
class HealingPotion(name: String) extends AbstractPotion(name) {

  /**
   * Delegates the consumption of this healing potion to the source
   * through double dispatch.
   *
   * @param source the entity attempting to consume the potion
   * @return true if the potion is consumed successfully, false otherwise
   */
  override def receiveConsume(source: Source): Boolean = {
    source.consumeHealingPotion(this)
  }
}
