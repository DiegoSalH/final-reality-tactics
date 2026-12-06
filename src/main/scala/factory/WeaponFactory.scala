package cl.uchile.dcc
package factory

import items.weapons.Weapon
import units.Character

/**
 * Defines the common interface for weapon factories.
 *
 * Implements the Factory Method pattern, allowing clients to create
 * weapons without depending on their concrete classes.
 * Character factories are the main clients of this interface.
 */
trait WeaponFactory {

  /**
   * Creates a new weapon with an optional owner.
   *
   * @param owner the character that owns the weapon, if any
   * @return the newly created weapon
   */
  def createWeapon(owner: Option[Character]): Weapon
}
