package cl.uchile.dcc
package actions

import munit.FunSuite
import items.weapons.{Sword, Weapon}
import units.{Knight, WhiteMage}

import scala.collection.mutable.ArrayBuffer

class EquipWeaponTest extends FunSuite{
  var equipAction: EquipWeapon = _
  var itemsList: List[Weapon] = _

  override def beforeEach(context: BeforeEach): Unit = {
    itemsList = List[Weapon]()
    equipAction = new EquipWeapon("Equip sword", itemsList)
  }

  test("An equip weapon action has a name and an item list") {
    assertEquals(equipAction.name, "Equip sword")
    assertEquals(equipAction.items, itemsList)
  }

  test("A knight can equip a sword") {
    val knight = new Knight(
      "Knight",
      maxHp = 100,
      defense = 20,
      weight = 10
    )

    val sword = new Sword(
      "Sword",
      damage = 30,
      weight = 10,
      owner = None
    )

    val equip = new EquipWeapon("Equip weapon", List(sword))
    knight.addAction(equip)

    val result = knight.doAction(equip, sword)

    assert(result)
    assertEquals(knight.weaponSlot, Some(sword))
  }

  test("A white mage cannot equip a sword") {
    val whiteMage = new WhiteMage(
      "White Mage",
      maxHp = 60,
      defense = 10,
      weight = 5,
      maxMana = 100
    )

    val sword = new Sword(
      "Sword",
      damage = 30,
      weight = 10,
      owner = None
    )

    val equip = new EquipWeapon("Equip weapon", List(sword))
    whiteMage.addAction(equip)

    val result = whiteMage.doAction(equip, sword)

    assert(!result)
    assertEquals(whiteMage.weaponSlot, None)
  }
}
