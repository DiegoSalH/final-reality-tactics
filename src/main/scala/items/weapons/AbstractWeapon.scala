package cl.uchile.dcc
package items.weapons

import units.Unit

abstract class AbstractWeapon(val name: String, val damage: Int, val weight: Int, var owner: Option[Unit]) extends Weapon
