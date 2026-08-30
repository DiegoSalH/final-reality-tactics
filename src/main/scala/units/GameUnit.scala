package cl.uchile.dcc
package units

import scala.collection.mutable.ArrayBuffer
import items.weapons.Weapon

trait GameUnit {
  def name: String
  def hp: Int
  def defense: Int
  def weight: Int

  def weaponSlot: Option[Weapon]
}
