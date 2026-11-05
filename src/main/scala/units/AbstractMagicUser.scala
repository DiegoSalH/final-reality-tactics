package cl.uchile.dcc
package units

import items.weapons.Weapon
import items.potions.{MagicStrengthPotion, ManaPotion}

import cl.uchile.dcc.exceptions.{InsufficientManaException, InvalidWeaponException}

/**
 * Base class for characters capable of using magic
 *
 * A magical character has all properties of a regular character and additionally
 * has mana points
 *
 * @param name the name of the character
 * @param maxHp the maximum health points of the character
 * @param defense the initial defense points of the character
 * @param weight the weight of the character
 * @param maxMana the max mana points of the character
 * */
abstract class AbstractMagicUser(name: String,
                                 maxHp: Int,
                                 defense: Int,
                                 weight: Int,
                                 val maxMana: Int,
                                 initialWeaponSlot: Option[Weapon] = None) extends AbstractCharacter(name, maxHp, defense, weight) with MagicUser {
  private var _mana: Int = maxMana
  def mana: Int = _mana

  override def spendMana(amount: Int): Unit = {
    if (amount >= 0) {
      if(_mana - amount < 0) {
        _mana = 0
      } else {
        _mana -= amount
      }
    }
  }

  override def restoreMana(amount: Int): Unit = {
    if (amount >= 0) {
      if (_mana + amount > maxMana) {
        _mana = maxMana
      } else {
        _mana += amount
      }
    }
  }

  override def consumeManaPotion(potion: ManaPotion): Boolean = {
    restoreMana((maxMana*0.3).toInt)
    true
  }

  private var _magicStrengthActive: Boolean = false

  /** Returns whether the next damaging spell is currently strengthened. */
  def magicStrengthActive: Boolean = _magicStrengthActive

  override def consumeMagicStrengthPotion(potion: MagicStrengthPotion): Boolean = {
    _magicStrengthActive = true
    true
  }

  /** Returns the magic damage after applying the active strength bonus, if any. */
  protected def boostedMagicDamage(baseDamage: Int): Int = {
    if (magicStrengthActive) {
      (baseDamage * 1.5).toInt
    } else {
      baseDamage
    }
  }

  /** Removes the active magic strength bonus. */
  protected def consumeMagicStrength(): Unit = {
    _magicStrengthActive = false
  }

  /**
   * Validates that the character has enough mana to cast a spell.
   *
   * @throws InsufficientManaException if current mana is lower than the spell cost
   */
  protected def validateMana(cost: Int, spellName: String): Unit = {
    if (mana < cost) {
      throw new InsufficientManaException(s"Not enough mana to cast $spellName")
    }
  }

  /**
   * Validates that the character has a magical weapon equipped.
   *
   * @throws InvalidWeaponException if no magical weapon is equipped
   */
  protected def validateMagicWeapon(): Unit = {
    if (weaponSlot.isEmpty || weaponSlot.get.magicDamageOption.isEmpty) {
      throw new InvalidWeaponException("A magical character must have a magical weapon to cast spells")
    }
  }

}
