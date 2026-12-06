package cl.uchile.dcc
package items.potions

import actions.Source

/**
 * Represent a fortress potion in the game
 *
 * @param name the name of the potion
 */
class FortressPotion(name: String) extends AbstractPotion(name) {

  /**
   * Delegates the consumption of this fortress potion to the source
   * through double dispatch.
   *
   * @param source the entity attempting to consume the potion
   * @return true if the potion is consumed successfully, false otherwise
   */
  override def receiveConsume(source: Source): Boolean = {
    source.consumeFortressPotion(this)
  }
}
