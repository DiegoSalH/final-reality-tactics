package cl.uchile.dcc
package items.weapons

import units.Unit

abstract class AbstractMagicWeapon(name: String, damage: Int, weight: Int, owner: Option[Unit], val magicDamage: Int) extends AbstractWeapon(name, damage, weight, owner) with MagicWeapon

