package cl.uchile.dcc
package units

import scala.collection.mutable.ArrayBuffer
import items.weapons.Weapon
import items.Item

class Knight(name: String,
             maxHp: Int,
             defense: Int,
             weight: Int,
             weaponSlot: Option[Weapon] = None,
             inventory: ArrayBuffer[Item] = ArrayBuffer[Item]()
            ) extends AbstractCharacter(name, maxHp, defense, weight, weaponSlot, inventory)
