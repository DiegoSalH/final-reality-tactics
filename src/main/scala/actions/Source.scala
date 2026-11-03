package cl.uchile.dcc
package actions

import items.weapons.{Bow, Dagger, Staff, Sword, Wand}
import items.potions.{FortressPotion, HealingPotion, MagicStrengthPotion, ManaPotion}

import cl.uchile.dcc.exceptions.InvalidWeaponException

trait Source {
  def name: String
  def actions: List[Action]
  def findAction(name: String): Option[Action]
  def doAction(action: Action, target: Target): Boolean
  def attack(target: Target): Boolean = false
  def move(target: Target): Boolean = false


  def equipSword(sword: Sword): Boolean = {
    throw new InvalidWeaponException(s"$name cannot equip Sword")
  }
  def equipDagger(dagger: Dagger): Boolean = {
    throw new InvalidWeaponException(s"$name cannot equip Dagger")
  }
  def equipBow(bow: Bow): Boolean = {
    throw new InvalidWeaponException(s"$name cannot equip Bow")
  }
  def equipWand(wand: Wand): Boolean = {
    throw new InvalidWeaponException(s"$name cannot equip Wand")
  }
  def equipStaff(staff: Staff): Boolean = {
    throw new InvalidWeaponException(s"$name cannot equip Staff")
  }


  def consumeHealingPotion(potion: HealingPotion): Boolean = false
  def consumeManaPotion(potion: ManaPotion): Boolean = false
  def consumeFortressPotion(potion: FortressPotion): Boolean = false
  def consumeMagicStrengthPotion(potion: MagicStrengthPotion): Boolean = false
  def castThunder(target: Target): Boolean = false
  def castMeteorite(target: Target): Boolean = false
  def castHeal(target: Target): Boolean = false
  def castPurify(target: Target): Boolean = false
}
