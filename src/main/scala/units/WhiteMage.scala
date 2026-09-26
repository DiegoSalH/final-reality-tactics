package cl.uchile.dcc
package units

import items.weapons.Weapon

class WhiteMage(name: String,
                maxHp: Int,
                defense: Int,
                weight: Int,
                mana: Int,
                weaponSlot: Option[Weapon] = None) extends AbstractMagicUser(name, maxHp, defense, weight, mana, weaponSlot)
