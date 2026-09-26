package cl.uchile.dcc
package units

import items.weapons.Weapon
import scala.collection.mutable.ArrayBuffer
import items.Item

abstract class AbstractMagicUser(name: String,
                                 maxHp: Int,
                                 defense: Int,
                                 weight: Int,
                                 val mana: Int,
                                 weaponSlot: Option[Weapon] = None,
                                 inventory: ArrayBuffer[Item] = ArrayBuffer[Item]()) extends AbstractCharacter(name, maxHp, defense, weight, weaponSlot, inventory) with MagicUser
