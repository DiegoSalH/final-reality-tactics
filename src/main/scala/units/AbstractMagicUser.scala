package cl.uchile.dcc
package units

import items.weapons.Weapon

abstract class AbstractMagicUser(name: String,
                                 maxHp: Int,
                                 defense: Int,
                                 weight: Int,
                                 val mana: Int,
                                 weaponSlot: Option[Weapon] = None) extends AbstractCharacter(name, maxHp, defense, weight, weaponSlot) with MagicUser
