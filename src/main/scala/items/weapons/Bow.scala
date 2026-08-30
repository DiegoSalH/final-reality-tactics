package cl.uchile.dcc
package items.weapons

import units.Unit

class Bow(name: String, damage: Int, weight: Int, owner:Option[Unit]) extends AbstractWeapon(name, damage, weight, owner)