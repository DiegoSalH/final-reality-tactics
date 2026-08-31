package cl.uchile.dcc
package units

import items.weapons.Weapon
import scala.collection.mutable.ArrayBuffer
import items.Item 

class Archer(name: String,
             hp: Int,
             defense: Int,
             weight: Int,
             weaponSlot: Option[Weapon] = None,
             inventory: ArrayBuffer[Item] = ArrayBuffer[Item]()
            ) extends AbstractCharacter(name, hp, defense, weight, weaponSlot, inventory)
