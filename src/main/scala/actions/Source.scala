package cl.uchile.dcc
package actions

import items.weapons.Sword

trait Source {
  def name: String
  def actions: List[Action]
  def findAction(name: String): Option[Action]
  def doAction(action: Action, target: Target): Boolean
  def attack(target: Target): Boolean = false
  def move(target: Target): Boolean = false
  def equipSword(sword: Sword): Boolean = false
}
