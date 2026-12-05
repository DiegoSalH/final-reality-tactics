package cl.uchile.dcc
package units

import items.weapons.Weapon
import items.Item

/**
 * Represents a playable character in the game
 *
 * A character is a game unit that can hold an equipped weapon
 * and has an inventory of usable items
 */
trait Character extends GameUnit {

  /** Return the weapon currently equipped by this character, if it has any */
  def weaponSlot: Option[Weapon]

  /** Equips the given weapon */
  def equipWeapon(weapon: Weapon): Unit

  /** Removes the equipped weapon */
  def unequipWeapon(): Unit

  /** Return an immutable list containing the items in this character inventory */
  def inventory: List[Item]

  def addItem(item: Item): Unit
}
