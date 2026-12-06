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
 * @param initialWeaponSlot the optional initial weapon parameter
 * */
abstract class AbstractMagicUser(name: String, maxHp: Int, defense: Int, weight: Int, val maxMana: Int, initialWeaponSlot: Option[Weapon] = None) extends AbstractCharacter(name, maxHp, defense, weight) with MagicUser {
  private var _mana: Int = maxMana

  /** Returns the current mana points of this character. */
  def mana: Int = _mana

  /**
   * Reduces the current mana points of this character.
   *
   * Mana cannot fall below zero. Negative amounts are ignored.
   *
   * @param amount the amount of mana to spend
   */
  override def spendMana(amount: Int): Unit = {
    if (amount >= 0) {
      if(_mana - amount < 0) {
        _mana = 0
      } else {
        _mana -= amount
      }
    }
  }

  /**
   * Restores mana without exceeding the maximum mana points.
   *
   * Negative amounts are ignored.
   *
   * @param amount the amount of mana to restore
   */
  override def restoreMana(amount: Int): Unit = {
    if (amount >= 0) {
      if (_mana + amount > maxMana) {
        _mana = maxMana
      } else {
        _mana += amount
      }
    }
  }

  /**
   * Applies the effect of a mana potion, restoring 30 percent
   * of the character's maximum mana points.
   *
   * @param potion the mana potion
   * @return true after applying the potion's effect
   */
  override def consumeManaPotion(potion: ManaPotion): Boolean = {
    restoreMana((maxMana*0.3).toInt)
    true
  }

  private var _magicStrengthActive: Boolean = false

  /** Returns whether the next damaging spell is currently strengthened. */
  def magicStrengthActive: Boolean = _magicStrengthActive

  /**
   * Activates the magic strength bonus for the next successful
   * damaging spell.
   *
   * @param potion the magic strength potion
   * @return true after activating the bonus
   */
  override def consumeMagicStrengthPotion(potion: MagicStrengthPotion): Boolean = {
    _magicStrengthActive = true
    true
  }

  /**
   * Calculates magical damage after applying the active strength bonus.
   *
   * @param baseDamage the original magical damage
   * @return the magical damage increased by 50 percent if the bonus is active,
   *         or the original damage otherwise
   */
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
   * @param cost the mana cost of the spell
   * @param spellName the name of the spell
   * @throws InsufficientManaException if the available mana is insufficient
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
