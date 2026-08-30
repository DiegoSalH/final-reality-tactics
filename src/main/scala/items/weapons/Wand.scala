package cl.uchile.dcc
package items.weapons

import units.Unit

class Wand(name: String, damage: Int, weight: Int, owner:Option[Unit], magicDamage: Int) extends AbstractMagicWeapon(name, damage, weight, owner, magicDamage)
