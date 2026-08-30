package cl.uchile.dcc
package items.weapons

import units.Character

abstract class AbstractWeapon(val name: String, val damage: Int, val weight: Int, var owner: Option[Character]) extends Weapon
