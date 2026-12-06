package cl.uchile.dcc
package units

import items.weapons.{Bow, Sword, Wand, Weapon}

/**
 * Represents an archer character in the game
 *
 * An archer is a non-magical character that can hold a weapon
 * and carry items in its inventory
 *
 * @param name the name of the archer
 * @param maxHp the maximum health points of the archer
 * @param defense the initial defense points of the archer
 * @param weight the weight of the archer
 * @param initialWeaponSlot the weapon initially equipped by the character, if there's any
 */
class Archer(name: String, maxHp: Int, defense: Int, weight: Int, initialWeaponSlot: Option[Weapon] = None) extends AbstractCharacter(name, maxHp, defense, weight) {

  /**
   * Equips the given sword.
   *
   * @param sword the sword to equip
   * @return true after equipping the weapon
   */
  override def equipSword(sword: Sword): Boolean = {
    setWeapon(sword)
    true
  }

  /**
   * Equips the given bow.
   *
   * @param bow the bow to equip
   * @return true after equipping the weapon
   */
  override def equipBow(bow: Bow): Boolean = {
    setWeapon(bow)
    true
  }

  /**
   * Equips the given wand.
   *
   * @param wand the wand to equip
   * @return true after equipping the weapon
   */
  override def equipWand(wand: Wand): Boolean = {
    setWeapon(wand)
    true
  }

  initialWeaponSlot.foreach(equipWeapon)

}
