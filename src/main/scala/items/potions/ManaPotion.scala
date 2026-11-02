package cl.uchile.dcc
package items.potions

import actions.Source

/**
 * Represent a mana potion in the game
 *
 * @param name the name of the potion
 */
class ManaPotion(name: String) extends AbstractPotion(name) {
  override def receiveConsume(source: Source): Boolean = {
    source.consumeManaPotion(this)
  }
}
