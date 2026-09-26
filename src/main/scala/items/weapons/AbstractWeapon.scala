package cl.uchile.dcc
package items.weapons

import units.Character
import items.AbstractItem

abstract class AbstractWeapon(name: String,
                              val damage: Int,
                              val weight: Int,
                              var owner: Option[Character]) extends AbstractItem(name) with Weapon
