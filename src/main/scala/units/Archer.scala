package cl.uchile.dcc
package units

import items.weapons.Weapon
import scala.collection.mutable.ArrayBuffer
import items.Item 

class Archer(name: String,
             maxHp: Int,
             defense: Int,
             weight: Int,
             weaponSlot: Option[Weapon] = None,
             inventory: ArrayBuffer[Item] = ArrayBuffer[Item]()
            ) extends AbstractCharacter(name, maxHp, defense, weight, weaponSlot, inventory)
