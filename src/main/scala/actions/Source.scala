package cl.uchile.dcc
package actions

import items.weapons.{Bow, Dagger, Staff, Sword, Wand}
import items.potions.{FortressPotion, HealingPotion, MagicStrengthPotion, ManaPotion}

trait Source {
  def name: String
  def actions: List[Action]
  def findAction(name: String): Option[Action]
  def doAction(action: Action, target: Target): Boolean
  def attack(target: Target): Boolean = false
  def move(target: Target): Boolean = false
  def equipSword(sword: Sword): Boolean = false
  def equipDagger(dagger: Dagger): Boolean = false
  def equipBow(bow: Bow): Boolean = false
  def equipWand(wand: Wand): Boolean = false
  def equipStaff(staff: Staff): Boolean = false
  def consumeHealingPotion(potion: HealingPotion): Boolean = false
  def consumeManaPotion(potion: ManaPotion): Boolean = false
  def consumeFortressPotion(potion: FortressPotion): Boolean = false
  def consumeMagicStrengthPotion(potion: MagicStrengthPotion): Boolean = false
  def castThunder(target: Target): Boolean = false
  def castMeteorite(target: Target): Boolean = false
  def castHeal(target: Target): Boolean = false
  def castPurify(target: Target): Boolean = false
}
