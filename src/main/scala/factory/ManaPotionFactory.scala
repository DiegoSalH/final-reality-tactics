package cl.uchile.dcc
package factory

import items.potions.{ManaPotion, Potion}

class ManaPotionFactory extends PotionFactory {
  override def createPotion(): Potion = {
    new ManaPotion("Mana Potion")
  }
}
