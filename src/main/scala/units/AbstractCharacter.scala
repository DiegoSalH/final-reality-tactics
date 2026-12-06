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
  def inventory: List[Item] = _inventory.toList

  override def addItem(item: Item): Unit = {
    _inventory += item
  }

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

  override def actionBarMax: Double = {
    weight + weaponSlot.map(_.weight * 0.5).getOrElse(0.0)
  }

  private var _weaponSlot: Option[Weapon] = None
  def weaponSlot: Option[Weapon] = _weaponSlot

  /**
   * Attempts to equip the given weapon according to character compatibility
   *
   * @param weapon the weapon that is going to be equipped
   */
  def equipWeapon(weapon: Weapon): Unit = {
    weapon.receiveEquip(this)
  }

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

  override def attack(target: Target): Boolean = {
    if (weaponSlot.isEmpty) {
      throw new InvalidWeaponException("A character must have a weapon to attack")
    } else {
      target.receiveAttack(weaponSlot.get.damage)
    }
  }

  override def consumeHealingPotion(potion: HealingPotion): Boolean = {
    heal((maxHp*0.2).toInt)
    true
  }

  private def increaseDefense(amount: Int): Unit = {
    if (amount >= 0) {
      _defense += amount
    }
  }

  override def consumeFortressPotion(potion: FortressPotion): Boolean = {
    increaseDefense((defense*0.15).toInt)
    true
  }

  override def receiveHeal(magicDamage: Int): Boolean = {
    validateCanReceiveAction()
    val amount = (maxHp * 0.2).toInt + magicDamage / 4
    heal(amount)
    true
  }

}
