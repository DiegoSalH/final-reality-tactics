package cl.uchile.dcc
package factory

import items.potions.{MagicStrengthPotion, Potion}

class MagicStrengthPotionFactory extends PotionFactory {
  override def createPotion(): Potion = {
    new MagicStrengthPotion("Magic Strength Potion")
  }
}
