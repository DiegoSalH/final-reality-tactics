package cl.uchile.dcc
package factory

import items.potions.{MagicStrengthPotion, Potion}

/**
 * Factory responsible for creating magic strength potions.
 */
class MagicStrengthPotionFactory extends PotionFactory {

  /**
   * Creates a new magic strength potion.
   *
   * @return the newly created magic strength potion
   */
  override def createPotion(): Potion = {
    new MagicStrengthPotion("Magic Strength Potion")
  }
}
