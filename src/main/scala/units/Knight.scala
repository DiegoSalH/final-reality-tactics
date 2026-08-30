package cl.uchile.dcc
package units

import scala.collection.mutable.ArrayBuffer
import items.weapons.Weapon

class Knight(name: String,
             hp: Int,
             defense: Int,
             weight: Int,
             weaponSlot: Option[Weapon] = None,
             inventory: ArrayBuffer[Any] = ArrayBuffer[Any]()
            ) extends AbstractCharacter(name, hp, defense, weight, weaponSlot, inventory)
