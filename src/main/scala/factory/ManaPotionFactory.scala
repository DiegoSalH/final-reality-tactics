package cl.uchile.dcc
package factory

import items.potions.{ManaPotion, Potion}

/**
 * Factory responsible for creating mana potions.
 */
class ManaPotionFactory extends PotionFactory {

  /**
   * Creates a new mana potion.
   *
   * @return the newly created mana potion
   */
  override def createPotion(): Potion = {
    new ManaPotion("Mana Potion")
  }
}
