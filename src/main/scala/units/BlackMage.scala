package cl.uchile.dcc
package units

import items.weapons.Weapon
import scala.collection.mutable.ArrayBuffer

class BlackMage(name: String,
                hp: Int,
                defense: Int,
                weight: Int,
                mana: Int,
                weaponSlot: Option[Weapon] = None,
                inventory: ArrayBuffer[Any] = ArrayBuffer[Any]()) extends AbstractMagicUser(name, hp, defense, weight, mana, weaponSlot, inventory)
