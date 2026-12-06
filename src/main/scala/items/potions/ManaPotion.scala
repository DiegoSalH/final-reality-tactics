package cl.uchile.dcc
package items.potions

import actions.Source

/**
 * Represent a mana potion in the game
 *
 * @param name the name of the potion
 */
class ManaPotion(name: String) extends AbstractPotion(name) {

  /**
   * Delegates the consumption of this mana potion to the source
   * through double dispatch.
   *
   * @param source the entity attempting to consume the potion
   * @return true if the potion is consumed successfully, false otherwise
   */
  override def receiveConsume(source: Source): Boolean = {
    source.consumeManaPotion(this)
  }
}
