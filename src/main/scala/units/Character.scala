package cl.uchile.dcc
package units

import scala.collection.mutable.ArrayBuffer
import items.weapons.Weapon
import items.Item

trait Character extends GameUnit {
  def weaponSlot: Option[Weapon]
  def inventory: ArrayBuffer[Item]
}
