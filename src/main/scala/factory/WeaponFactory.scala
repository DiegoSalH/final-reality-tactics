package cl.uchile.dcc
package factory

import items.weapons.Weapon
import units.Character

trait WeaponFactory {
  def createWeapon(owner: Option[Character]): Weapon
}
