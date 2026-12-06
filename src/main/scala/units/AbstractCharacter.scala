package cl.uchile.dcc
package units

import scala.collection.mutable.ArrayBuffer
import items.Item
import items.weapons.Weapon

import cl.uchile.dcc.actions.Target
import items.potions.{Potion, FortressPotion, HealingPotion}

import cl.uchile.dcc.exceptions.InvalidWeaponException

/**
 * Base class for all playable characters in the game
 *
 * A character extends the basic properties of a game unit by providing a weapon slot
 * and an inventory of items
 *
 * @param name the name of the character
 * @param maxHp the maximum health points of the character
 * @param defense the initial defense points of the character
 * @param weight the weight of the character
 */
abstract class AbstractCharacter(name: String, maxHp: Int, defense: Int, weight: Int) extends AbstractUnit(name, maxHp, defense, weight) with Character {
  private val _inventory: ArrayBuffer[Item] = ArrayBuffer[Item]()

  /** Returns an immutable list of the items in the inventory. */
  def inventory: List[Item] = _inventory.toList

  /**
   * Adds an item to the character's inventory.
   *
   * @param item the item to add
   */
  override def addItem(item: Item): Unit = {
    _inventory += item
  }

  /**
   * Attempts to consume a potion from the character's inventory.
   *
   * The potion is removed from the inventory only if its
   * consumption succeeds.
   *
   * @param potion the potion to consume
   * @return true if the potion is consumed successfully, false otherwise
   */
  override def consumePotion(potion: Potion): Boolean = {
    if (!_inventory.contains(potion)) {
      false
    } else if (potion.receiveConsume(this)) {
      _inventory -= potion
      true
    } else {
      false
    }
  }

  /**
   * Calculates the action bar threshold of this character.
   *
   * Includes the character's weight and half the weight of
   * the equipped weapon, if any.
   *
   * @return the maximum value of the action bar
   */
  override def actionBarMax: Double = {
    weight + weaponSlot.map(_.weight * 0.5).getOrElse(0.0)
  }

  private var _weaponSlot: Option[Weapon] = None

  /** Returns the currently equipped weapon, if any. */
  def weaponSlot: Option[Weapon] = _weaponSlot

  /**
   * Attempts to equip the given weapon according to character compatibility
   *
   * @param weapon the weapon that is going to be equipped
   */
  def equipWeapon(weapon: Weapon): Unit = {
    weapon.receiveEquip(this)
  }

  /**
   * Attempts to equip a weapon from the character's inventory.
   *
   * Delegates compatibility validation to the weapon through
   * double dispatch. The weapon remains in the inventory.
   *
   * @param weapon the weapon to equip
   * @return true if the weapon is equipped successfully, false otherwise
   * @throws InvalidWeaponException if the weapon is incompatible
   */
  override def equipInventoryWeapon(weapon: Weapon): Boolean = {
    if (!_inventory.contains(weapon)) {
      false
    } else {
      weapon.receiveEquip(this)
    }
  }

  /**
   * Directly assigns a validated weapon to this character.
   *
   * This method is used by compatible weapon-specific equip operations.
   */
  protected def setWeapon(weapon: Weapon): Unit = {
    _weaponSlot = Some(weapon)
  }


  /** Unequip the weapon currently in the weaponSlot */
  def unequipWeapon(): Unit = {
    _weaponSlot = None
  }

  /**
   * Attacks the given target using the equipped weapon.
   *
   * @param target the target of the attack
   * @return true if the attack succeeds, false otherwise
   * @throws InvalidWeaponException if no weapon is equipped
   */
  override def attack(target: Target): Boolean = {
    if (weaponSlot.isEmpty) {
      throw new InvalidWeaponException("A character must have a weapon to attack")
    } else {
      target.receiveAttack(weaponSlot.get.damage)
    }
  }

  /**
   * Applies the effect of a healing potion, restoring 20 percent
   * of the character's maximum health points.
   *
   * @param potion the healing potion
   * @return true after applying the potion's effect
   */
  override def consumeHealingPotion(potion: HealingPotion): Boolean = {
    heal((maxHp*0.2).toInt)
    true
  }

  private def increaseDefense(amount: Int): Unit = {
    if (amount >= 0) {
      _defense += amount
    }
  }

  /**
   * Applies the effect of a fortress potion, increasing
   * the character's current defense by 15 percent.
   *
   * @param potion the fortress potion
   * @return true after applying the potion's effect
   */
  override def consumeFortressPotion(potion: FortressPotion): Boolean = {
    increaseDefense((defense*0.15).toInt)
    true
  }

  /**
   * Receives the Heal spell, restoring health based on the
   * character's maximum health and the incoming magical damage.
   *
   * @param magicDamage the magical damage used to calculate healing
   * @return true if the spell is received successfully
   * @throws exceptions.DefeatedTargetException if this character is defeated
   */
  override def receiveHeal(magicDamage: Int): Boolean = {
    validateCanReceiveAction()
    val amount = (maxHp * 0.2).toInt + magicDamage / 4
    heal(amount)
    true
  }

}
