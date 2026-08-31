package cl.uchile.dcc
package items.weapons

import units.GameUnit

abstract class AbstractMagicWeapon(name: String,
                                   damage: Int,
                                   weight: Int,
                                   owner: Option[GameUnit],
                                   val magicDamage: Int) extends AbstractWeapon(name, damage, weight, owner) with MagicWeapon

