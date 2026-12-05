package cl.uchile.dcc
package factory

import items.potions.Potion

trait PotionFactory {
  def createPotion(): Potion
}
