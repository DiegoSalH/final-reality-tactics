package cl.uchile.dcc
package items.potions

import actions.Source

/**
 * Represent a fortress potion in the game
 *
 * @param name the name of the potion
 */
class FortressPotion(name: String) extends AbstractPotion(name) {
  override def receiveConsume(source: Source): Boolean = {
    source.consumeFortressPotion(this)
  }
}
