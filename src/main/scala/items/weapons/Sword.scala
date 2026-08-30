package cl.uchile.dcc
package items.weapons

import units.GameUnit

class Sword(name: String, damage: Int, weight: Int, owner:Option[GameUnit]) extends AbstractWeapon(name, damage, weight, owner)

