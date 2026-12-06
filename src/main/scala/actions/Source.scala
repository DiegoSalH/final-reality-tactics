package cl.uchile.dcc
package actions

import items.weapons.{Bow, Dagger, Staff, Sword, Wand, Weapon}
import items.potions.{Potion, FortressPotion, HealingPotion, MagicStrengthPotion, ManaPotion}

import cl.uchile.dcc.exceptions.InvalidWeaponException

/**
 * Represents an entity capable of performing actions.
 *
 * A source exposes the operations that actions may request through
 * double dispatch. Concrete unit types override the operations they support.
 */
trait Source {

  /** Returns the name of this source. */
  def name: String

  /** Returns the actions currently available to this source. */
  def actions: List[Action]

  /**
   * Finds an available action by name.
   *
   * @param name the name of the action to find
   * @return the matching action, or None if it is not available
   */
  def findAction(name: String): Option[Action]

  /**
   * Attempts to perform an available action on the given target.
   *
   * @param action the action to perform
   * @param target the target of the action
   * @return true if the action succeeds, false otherwise
   */
  def doAction(action: Action, target: Target): Boolean

  /** Attempts to attack the given target. */
  def attack(target: Target): Boolean = false

  /** Attempts to move to the given target. */
  def move(target: Target): Boolean = false

  /**
   * Attempts to equip the given sword.
   *
   * @throws InvalidWeaponException if this source cannot equip swords
   */
  def equipSword(sword: Sword): Boolean = {
    throw new InvalidWeaponException(s"$name cannot equip Sword")
  }

  /**
   * Attempts to equip the given dagger.
   *
   * @throws InvalidWeaponException if this source cannot equip daggers
   */
  def equipDagger(dagger: Dagger): Boolean = {
    throw new InvalidWeaponException(s"$name cannot equip Dagger")
  }

  /**
   * Attempts to equip the given bow.
   *
   * @throws InvalidWeaponException if this source cannot equip bows
   */
  def equipBow(bow: Bow): Boolean = {
    throw new InvalidWeaponException(s"$name cannot equip Bow")
  }

  /**
   * Attempts to equip the given wand.
   *
   * @throws InvalidWeaponException if this source cannot equip wands
   */
  def equipWand(wand: Wand): Boolean = {
    throw new InvalidWeaponException(s"$name cannot equip Wand")
  }

  /**
   * Attempts to equip the given staff.
   *
   * @throws InvalidWeaponException if this source cannot equip staffs
   */
  def equipStaff(staff: Staff): Boolean = {
    throw new InvalidWeaponException(s"$name cannot equip Staff")
  }

  /**
   * Attempts to consume a potion from the source's inventory.
   *
   * Unsupported sources return false by default.
   *
   * @param potion the potion to consume
   * @return true if the potion is consumed successfully, false otherwise
   */
  def consumePotion(potion: Potion): Boolean = false

  /** Attempts to consume the given healing potion. */
  def consumeHealingPotion(potion: HealingPotion): Boolean = false

  /** Attempts to consume the given mana potion. */
  def consumeManaPotion(potion: ManaPotion): Boolean = false

  /** Attempts to consume the given fortress potion. */
  def consumeFortressPotion(potion: FortressPotion): Boolean = false

  /** Attempts to consume the given magic strength potion. */
  def consumeMagicStrengthPotion(potion: MagicStrengthPotion): Boolean = false

  /** Attempts to cast Thunder on the given target. */
  def castThunder(target: Target): Boolean = false

  /** Attempts to cast Meteorite on the given target. */
  def castMeteorite(target: Target): Boolean = false

  /** Attempts to cast Heal on the given target. */
  def castHeal(target: Target): Boolean = false

  /** Attempts to cast Purify on the given target. */
  def castPurify(target: Target): Boolean = false

  /**
   * Attempts to equip a weapon from the source's inventory.
   *
   * Unsupported sources return false by default.
   *
   * @param weapon the weapon to equip
   * @return true if the weapon is equipped successfully, false otherwise
   */
  def equipInventoryWeapon(weapon: Weapon): Boolean = false
}
