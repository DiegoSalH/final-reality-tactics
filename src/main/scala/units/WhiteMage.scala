package cl.uchile.dcc
package units

import items.weapons.{Bow, Staff, Wand, Weapon}

import actions.Target

/**
 * Represents a white mage character in the game
 *
 * A white mage is a magical character with mana that can hold a
 * weapon and carry items in its inventory
 *
 * @param name the name of the white mage
 * @param maxHp the maximum health points of the white mage
 * @param defense the initial defense points of the white mage
 * @param weight the weight of the white mage
 * @param maxMana the mana points of the white mage
 * @param initialWeaponSlot the weapon initially equipped by the white mage, if there's any
 */
class WhiteMage(name: String, maxHp: Int, defense: Int, weight: Int, maxMana: Int, initialWeaponSlot: Option[Weapon] = None) extends AbstractMagicUser(name, maxHp, defense, weight, maxMana) {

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

  /**
   * Equips the given staff.
   *
   * @param staff the staff to equip
   * @return true after equipping the weapon
   */
  override def equipStaff(staff: Staff): Boolean = {
    setWeapon(staff)
    true
  }

  initialWeaponSlot.foreach(equipWeapon)


  /**
   * Casts Heal on the given target using the equipped magical weapon.
   *
   * A successful spell consumes 15 mana points.
   *
   * @param target the character to heal
   * @return true if the spell succeeds, false otherwise
   * @throws exceptions.InsufficientManaException if there is insufficient mana
   * @throws exceptions.InvalidWeaponException    if no magical weapon is equipped
   */
  override def castHeal(target: Target): Boolean = {

    validateMana(15, "Heal")
    validateMagicWeapon()

    if (weaponSlot.isEmpty) {
      false
    } else if (weaponSlot.get.magicDamageOption.isEmpty) {
      false
    } else {
      val magicDamage = weaponSlot.get.magicDamageOption.get

      val success = target.receiveHeal(magicDamage)

      if (success) {
        spendMana(15)
      }

      success
    }
  }

  /**
   * Casts Purify on the given target using the equipped magical weapon.
   *
   * A successful spell consumes 25 mana points and removes the active
   * magic strength bonus, if any.
   *
   * @param target the enemy targeted by the spell
   * @return true if the spell succeeds, false otherwise
   * @throws exceptions.InsufficientManaException if there is insufficient mana
   * @throws exceptions.InvalidWeaponException    if no magical weapon is equipped
   */
  override def castPurify(target: Target): Boolean = {

    validateMana(25, "Purify")
    validateMagicWeapon()

    if (weaponSlot.isEmpty) {
      false
    } else if (weaponSlot.get.magicDamageOption.isEmpty) {
      false
    } else {
      val baseMagicDamage = weaponSlot.get.magicDamageOption.get
      val magicDamage = boostedMagicDamage(baseMagicDamage)

      val success = target.receivePurify(magicDamage)

      if (success) {
        spendMana(25)

        if (magicStrengthActive) {
          consumeMagicStrength()
        }
      }
      success
    }
  }

}
