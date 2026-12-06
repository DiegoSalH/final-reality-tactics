package cl.uchile.dcc
package factory

import items.potions.Potion

/**
 * Defines the common interface for potion factories.
 *
 * Implements the Factory Method pattern to encapsulate potion creation.
 * Character factories use this interface to generate initial resources.
 */
trait PotionFactory {

  /**
   * Creates a new potion.
   *
   * @return the newly created potion
   */
  def createPotion(): Potion
}
