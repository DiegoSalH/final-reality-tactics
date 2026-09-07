package cl.uchile.dcc
package actions

import munit.FunSuite
import items.Item
import scala.collection.mutable.ArrayBuffer

class EquipWeapon extends FunSuite{
  var equipAction: EquipWeapon = _
  var itemsList: ArrayBuffer[Item] = _

  override def beforeEach(context: BeforeEach): Unit = {
    itemsList = ArrayBuffer[Item]()
    equipAction = new EquipWeapon("Equip sword", itemsList)
  }

  test("An equip weapon action has a name and an item list") {
    assertEquals(equipAction.name, "Equip sword")
    assertEquals(equipAction.items, itemsList)
  }
}
