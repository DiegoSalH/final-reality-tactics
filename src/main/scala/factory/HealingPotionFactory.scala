package cl.uchile.dcc
package factory

import items.potions.{HealingPotion, Potion}

class HealingPotionFactory extends PotionFactory {
  override def createPotion(): Potion = {
    new HealingPotion("Healing Potion")
  }
}
