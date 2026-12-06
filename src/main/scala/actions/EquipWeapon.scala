package cl.uchile.dcc
package actions

import items.weapons.Weapon

/**
 * Represents an action for equipping a weapon.
 *
 * Stores the weapons available to the action and delegates
 * inventory and compatibility validation to the source.
 *
 * @param name the name of the action
 * @param items the weapons available to this action
 */
class EquipWeapon(val name: String, val items: List[Weapon]) extends Action {

  /**
   * Attempts to equip the selected weapon.
   *
   * Validates that the target is one of the available weapon instances
   * before delegating the equip operation to the source.
   *
   * @param source the entity attempting to equip the weapon
   * @param target the selected weapon
   * @return true if the weapon is equipped successfully, false otherwise
   */
  override def execute(source: Source, target: Target): Boolean = {
    items.find(weapon => weapon eq target) match {
      case Some(weapon) => source.equipInventoryWeapon(weapon)
      case None => false
    }
  }
}
