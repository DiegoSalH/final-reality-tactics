package cl.uchile.dcc
package factory

import items.potions.{HealingPotion, Potion}

/**
 * Factory responsible for creating healing potions.
 */
class HealingPotionFactory extends PotionFactory {

  /**
   * Creates a new healing potion.
   *
   * @return the newly created healing potion
   */
  override def createPotion(): Potion = {
    new HealingPotion("Healing Potion")
  }
}
