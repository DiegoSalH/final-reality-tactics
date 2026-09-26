package cl.uchile.dcc
package units

import scala.collection.mutable.ArrayBuffer
import items.Item
import items.weapons.Weapon

abstract class AbstractCharacter(
                                  name: String,
                                  maxHp: Int, defense: Int,
                                  weight: Int,
                                  var weaponSlot: Option[Weapon] = None
                                ) extends AbstractUnit(name, maxHp, defense, weight) with Character {
  private val _inventory: ArrayBuffer[Item] = ArrayBuffer[Item]()
  def inventory: List[Item] = _inventory.toList 
}
