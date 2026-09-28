package cl.uchile.dcc
package units

import munit.FunSuite

class WhiteMageTest extends FunSuite {
  var whiteMage: WhiteMage = _

  override def beforeEach(context: BeforeEach): Unit = {
    whiteMage = new WhiteMage("MagoBlanco", maxHp = 60, defense = 10, weight = 5, mana = 100)
  }

  test("A white mage should have mana aside of standard stats") {
    assertEquals(whiteMage.name, "MagoBlanco")
    assertEquals(whiteMage.hp, 60)
    assertEquals(whiteMage.defense, 10)
    assertEquals(whiteMage.weight, 5)
    assertEquals(whiteMage.mana, 100)
  }

  test("A white mage starts with empty inventory") {
    assert(whiteMage.inventory.isEmpty)
  }
  
  test("A white mage start with an empty weapon slot ") {
    assertEquals(whiteMage.weaponSlot, None)
  }

  test("A white mage receives damage") {
    whiteMage.receiveDamage(30)
    assertEquals(whiteMage.hp, 30)
  }

  test("Health cannot go below zero") {
    whiteMage.receiveDamage(150)
    assertEquals(whiteMage.hp, 0)
  }

  test("A white mage can recover health") {
    whiteMage.receiveDamage(50)
    whiteMage.heal(20)
    assertEquals(whiteMage.hp, 30)
  }

  test("Health cannot exceed maximum health") {
    whiteMage.receiveDamage(20)
    whiteMage.heal(100)
    assertEquals(whiteMage.hp, whiteMage.maxHp)
  }

  test("Negative damage and healing are ignored") {
    whiteMage.receiveDamage(-20)
    assertEquals(whiteMage.hp, 60)

    whiteMage.receiveDamage(40)
    whiteMage.heal(-20)
    assertEquals(whiteMage.hp, 20)
  }
}
