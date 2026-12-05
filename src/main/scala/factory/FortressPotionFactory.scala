package cl.uchile.dcc
package factory

import items.potions.{FortressPotion, Potion}

class FortressPotionFactory extends PotionFactory {
  override def createPotion(): Potion = {
    new FortressPotion("Fortress Potion")
  }
}
