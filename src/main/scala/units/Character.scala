package cl.uchile.dcc
package units

import items.weapons.Weapon
import items.Item

trait Character extends GameUnit {
  def weaponSlot: Option[Weapon]
  def inventory: List[Item]
}
