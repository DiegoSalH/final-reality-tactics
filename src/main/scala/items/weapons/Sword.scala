package cl.uchile.dcc
package items.weapons

import units.Character

class Sword(name: String, damage: Int, weight: Int, owner:Option[Character]) extends AbstractWeapon(name, damage, weight, owner)

