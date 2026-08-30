package cl.uchile.dcc
package items.weapons

import units.Character

class AbstractMagicWeapon(name: String, damage: Int, weight: Int, owner: Option[Character], val magicDamage: Int) extends AbstractWeapon(name, damage, weight, owner) with MagicWeapon

