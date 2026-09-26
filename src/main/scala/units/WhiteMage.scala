package cl.uchile.dcc
package units

import items.weapons.Weapon
import scala.collection.mutable.ArrayBuffer
import items.Item

class WhiteMage(name: String,
                maxHp: Int,
                defense: Int,
                weight: Int,
                mana: Int,
                weaponSlot: Option[Weapon] = None,
                inventory: ArrayBuffer[Item] = ArrayBuffer[Item]()) extends AbstractMagicUser(name, maxHp, defense, weight, mana, weaponSlot, inventory)
