package cl.uchile.dcc
package units

import items.weapons.Weapon


class Knight(name: String,
             maxHp: Int,
             defense: Int,
             weight: Int,
             weaponSlot: Option[Weapon] = None) extends AbstractCharacter(name, maxHp, defense, weight, weaponSlot)
