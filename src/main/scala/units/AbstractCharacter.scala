package cl.uchile.dcc
package units

import scala.collection.mutable.ArrayBuffer
import items.Item
import items.weapons.Weapon

abstract class AbstractCharacter(
                                  name: String,
                                  hp: Int, defense: Int,
                                  weight: Int,
                                  var weaponSlot: Option[Weapon] = None,
                                  val inventory: ArrayBuffer[Item] = ArrayBuffer[Item]()
                                ) extends AbstractUnit(name, hp, defense, weight) with Character
