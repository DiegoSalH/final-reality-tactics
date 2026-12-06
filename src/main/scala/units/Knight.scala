package cl.uchile.dcc
package units

import items.weapons.{Bow, Dagger, Sword, Weapon}

/**
 * Represents a knight character in the game
 *
 * A knight is a non-magical character that can hold a weapon
 * and carry items in its inventory
 *
 * @param name the name of the knight
 * @param maxHp the maximum health points of the knight
 * @param defense the initial defense points of the knight
 * @param weight the weight of the knight
 * @param initialWeaponSlot the weapon initially equipped by the character, if there's any
 */
class Knight(name: String, maxHp: Int, defense: Int, weight: Int, initialWeaponSlot: Option[Weapon] = None) extends AbstractCharacter(name, maxHp, defense, weight) {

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
   * Equips the given dagger.
   *
   * @param dagger the dagger to equip
   * @return true after equipping the weapon
   */
  override def equipDagger(dagger: Dagger): Boolean = {
    setWeapon(dagger)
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

  initialWeaponSlot.foreach(equipWeapon)

}
