package cl.uchile.dcc
package items.weapons

import units.Unit

trait Weapon {
  def name: String
  def damage: Int
  def weight: Int
  def owner: Option[Unit]
}
