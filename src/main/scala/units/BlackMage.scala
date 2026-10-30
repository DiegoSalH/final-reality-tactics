package cl.uchile.dcc
package units

import items.weapons.{Dagger, Staff, Wand, Weapon}

/**
 * Represents a black mage character in the game
 *
 * A black mage is a magical character with mana that can hold a
 * weapon and carry items in its inventory
 *
 * @param name the name of the black mage
 * @param maxHp the maximum health points of the black mage
 * @param defense the initial defense points of the black mage
 * @param weight the weight of the black mage
 * @param maxMana the mana points of the black mage
 * @param weaponSlot the weapon initially equipped by the black mage, if there's any
 */
class BlackMage(name: String,
                maxHp: Int,
                defense: Int,
                weight: Int,
                maxMana: Int,
                weaponSlot: Option[Weapon] = None) extends AbstractMagicUser(name, maxHp, defense, weight, maxMana, weaponSlot) {

  override def equipDagger(dagger: Dagger): Boolean = {
    equipWeapon(dagger)
    true
  }
  override def equipWand(wand: Wand): Boolean = {
    equipWeapon(wand)
    true
  }
  override def equipStaff(staff: Staff): Boolean = {
    equipWeapon(staff)
    true
  }
}
