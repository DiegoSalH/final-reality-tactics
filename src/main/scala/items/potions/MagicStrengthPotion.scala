package cl.uchile.dcc
package items.potions

import actions.Source

/**
 * Represent a magic strength potion in the game
 *
 * @param name the name of the potion
 */
class MagicStrengthPotion(name: String) extends AbstractPotion(name) {
  override def receiveConsume(source: Source): Boolean = {
    source.consumeMagicStrengthPotion(this)
  }
}
