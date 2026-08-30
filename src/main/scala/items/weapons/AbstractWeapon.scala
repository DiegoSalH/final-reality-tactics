package cl.uchile.dcc
package items.weapons

import units.GameUnit

abstract class AbstractWeapon(val name: String, val damage: Int, val weight: Int, var owner: Option[GameUnit]) extends Weapon
