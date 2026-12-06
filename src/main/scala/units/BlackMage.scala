package cl.uchile.dcc
package units

import items.weapons.{Dagger, Staff, Wand, Weapon}

import actions.Target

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
 * @param initialWeaponSlot the weapon initially equipped by the black mage, if there's any
 */
class BlackMage(name: String, maxHp: Int, defense: Int, weight: Int, maxMana: Int, initialWeaponSlot: Option[Weapon] = None) extends AbstractMagicUser(name, maxHp, defense, weight, maxMana) {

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
   * Casts Thunder on the given target using the equipped magical weapon.
   *
   * A successful spell consumes 20 mana points and removes the active
   * magic strength bonus, if any.
   *
   * @param target the target of the spell
   * @return true if the spell succeeds, false otherwise
   * @throws exceptions.InsufficientManaException if there is insufficient mana
   * @throws exceptions.InvalidWeaponException    if no magical weapon is equipped
   */
  override def castThunder(target: Target): Boolean = {

    validateMana(20, "Thunder")
    validateMagicWeapon()

    if (weaponSlot.isEmpty) {
      false
    } else if (weaponSlot.get.magicDamageOption.isEmpty) {
      false
    } else {
      val baseDamage = weaponSlot.get.magicDamageOption.get
      val damage = boostedMagicDamage(baseDamage)
      val success = target.receiveThunder(damage)
      if (success) {
        spendMana(20)
        if (magicStrengthActive) {
          consumeMagicStrength()
        }
      }
      success
    }
  }

  /**
   * Casts Meteorite on the given target using the equipped magical weapon.
   *
   * A successful spell consumes 50 mana points and removes the active
   * magic strength bonus, if any.
   *
   * @param target the target of the spell
   * @return true if the spell succeeds, false otherwise
   * @throws exceptions.InsufficientManaException if there is insufficient mana
   * @throws exceptions.InvalidWeaponException    if no magical weapon is equipped
   */
  override def castMeteorite(target: Target): Boolean = {

    validateMana(50, "Meteorite")
    validateMagicWeapon()

    if (weaponSlot.isEmpty) {
      false
    } else if (weaponSlot.get.magicDamageOption.isEmpty) {
      false
    } else {
      val baseDamage = weaponSlot.get.magicDamageOption.get
      val damage = boostedMagicDamage(baseDamage)

      val success = target.receiveMeteorite(damage)

      if (success) {
        spendMana(50)

        if (magicStrengthActive) {
          consumeMagicStrength()
        }
      }
      success
    }
  }
}
