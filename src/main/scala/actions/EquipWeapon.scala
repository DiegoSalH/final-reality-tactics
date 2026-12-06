package cl.uchile.dcc
package actions

import items.weapons.Weapon

/**
 * Represents an action for equipping a weapon
 *
 * The action stores the weapons that may be used when performing it
 *
 * @param name the name of the action
 * @param items the weapons available to this action
 */
class EquipWeapon(val name: String, val items: List[Weapon]) extends Action {
  override def execute(source: Source, target: Target): Boolean = {
    items.find(weapon => weapon eq target) match {
      case Some(weapon) => source.equipInventoryWeapon(weapon)
      case None => false
    }
  }
}
