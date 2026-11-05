package cl.uchile.dcc
package units

import items.weapons.{Dagger, Sword, Weapon}

/**
 * Represents a thief character in the game
 *
 * A thief is a non-magical character that can hold a weapon
 * and carry items in its inventory
 *
 * @param name the name of the thief
 * @param maxHp the maximum health points of the thief
 * @param defense the initial defense points of the thief
 * @param weight the weight of the thief
 * @param initialWeaponSlot the weapon initially equipped by the character, if there's any
 */
class Thief(name: String,
            maxHp: Int,
            defense: Int,
            weight: Int,
            initialWeaponSlot: Option[Weapon] = None) extends AbstractCharacter(name, maxHp, defense, weight) {

  override def equipDagger(dagger: Dagger): Boolean = {
    setWeapon(dagger)
    true
  }
  override def equipSword(sword: Sword): Boolean = {
    setWeapon(sword)
    true
  }

  initialWeaponSlot.foreach(equipWeapon)

}
