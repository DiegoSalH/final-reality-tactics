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
  override def receiveConsume(source: Source): Boolean = {
    source.consumeHealingPotion(this)
  }
}
