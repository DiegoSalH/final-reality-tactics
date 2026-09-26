package cl.uchile.dcc
package items.weapons

import units.Character
import items.Item

trait Weapon extends Item{
  def damage: Int
  def weight: Int
  def owner: Option[Character]
}
