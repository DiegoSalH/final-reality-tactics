package cl.uchile.dcc
package factory

import items.potions.{FortressPotion, Potion}

/**
 * Factory responsible for creating fortress potions.
 */
class FortressPotionFactory extends PotionFactory {

  /**
   * Creates a new fortress potion.
   *
   * @return the newly created fortress potion
   */
  override def createPotion(): Potion = {
    new FortressPotion("Fortress Potion")
  }
}
