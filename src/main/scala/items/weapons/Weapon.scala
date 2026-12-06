package cl.uchile.dcc
package items.weapons

import units.Character
import items.Item
import actions.Target

/**
 * Represents a weapon that can be used by a character
 *
 * A weapon has attack damage, weight and an optional owner.
 */
trait Weapon extends Item with Target{

  /** Returns the damage points of this weapon */
  def damage: Int

  /** Returns the weight of this weapon */
  def weight: Int

  /** Returns the character that owns this weapon, if there's any */
  def owner: Option[Character]

  /**
   * Returns the magical damage of this weapon, if available.
   *
   * @return None by default, since regular weapons do not provide magical damage
   */
  def magicDamageOption: Option[Int] = None
}
