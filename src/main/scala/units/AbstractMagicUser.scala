package cl.uchile.dcc
package units

import items.weapons.Weapon
import scala.collection.mutable.ArrayBuffer

abstract class AbstractMagicUser(name: String,
                                 hp: Int,
                                 defense: Int,
                                 weight: Int,
                                 val mana: Int,
                                 weaponSlot: Option[Weapon] = None,
                                 inventory: ArrayBuffer[Any] = ArrayBuffer[Any]()) extends AbstractCharacter(name, hp, defense, weight, weaponSlot, inventory) with MagicUser
