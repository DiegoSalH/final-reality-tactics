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
class Knight(name: String,
             maxHp: Int,
             defense: Int,
             weight: Int,
             initialWeaponSlot: Option[Weapon] = None) extends AbstractCharacter(name, maxHp, defense, weight) {

  override def equipSword(sword: Sword): Boolean = {
    setWeapon(sword)
    true
  }
  override def equipDagger(dagger: Dagger): Boolean = {
    setWeapon(dagger)
    true
  }
  override def equipBow(bow: Bow): Boolean = {
    setWeapon(bow)
    true
  }

  initialWeaponSlot.foreach(equipWeapon)

}
