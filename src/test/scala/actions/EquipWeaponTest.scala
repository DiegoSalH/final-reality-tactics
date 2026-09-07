package cl.uchile.dcc
package actions

import munit.FunSuite
import items.weapons.Weapon
import scala.collection.mutable.ArrayBuffer

class EquipWeaponTest extends FunSuite{
  var equipAction: EquipWeapon = _
  var itemsList: ArrayBuffer[Weapon] = _

  override def beforeEach(context: BeforeEach): Unit = {
    itemsList = ArrayBuffer[Weapon]()
    equipAction = new EquipWeapon("Equip sword", itemsList)
  }

  test("An equip weapon action has a name and an item list") {
    assertEquals(equipAction.name, "Equip sword")
    assertEquals(equipAction.items, itemsList)
  }
}
