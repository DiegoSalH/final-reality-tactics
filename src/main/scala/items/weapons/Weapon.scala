package cl.uchile.dcc
package items.weapons

import units.Character

trait Weapon {
  def name: String
  def damage: Int
  def weight: Int
  def owner: Option[Character]
}
