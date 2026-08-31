package cl.uchile.dcc
package items.weapons

import units.GameUnit
import items.AbstractItem

abstract class AbstractWeapon(name: String,
                              val damage: Int,
                              val weight: Int,
                              var owner: Option[GameUnit]) extends AbstractItem(name) with Weapon
