package cl.uchile.dcc
package units

import items.weapons.Weapon
import scala.collection.mutable.ArrayBuffer

class Archer(name: String,
             hp: Int,
             defense: Int,
             weight: Int,
             weaponSlot: Option[Weapon] = None,
             inventory: ArrayBuffer[Any] = ArrayBuffer[Any]()
            ) extends AbstractCharacter(name, hp, defense, weight, weaponSlot, inventory)
