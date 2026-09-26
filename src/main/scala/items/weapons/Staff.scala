package cl.uchile.dcc
package items.weapons

import units.Character

class Staff(name: String, damage: Int, weight: Int, owner:Option[Character], magicDamage: Int) extends AbstractMagicWeapon(name, damage, weight, owner, magicDamage)
