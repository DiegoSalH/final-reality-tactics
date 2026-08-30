package cl.uchile.dcc
package items.weapons

import units.GameUnit

class Wand(name: String, damage: Int, weight: Int, owner:Option[GameUnit], magicDamage: Int) extends AbstractMagicWeapon(name, damage, weight, owner, magicDamage)
