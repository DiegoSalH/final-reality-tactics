package cl.uchile.dcc
package units

import munit.FunSuite

class BlackMageTest extends FunSuite {
  var blackMage: BlackMage = _

  override def beforeEach(context: BeforeEach): Unit = {
    blackMage = new BlackMage("MagoNegro", maxHp = 60, defense = 10, weight = 5, mana = 100)
  }

  test("A black mage should have mana aside of standard stats") {
    assertEquals(blackMage.name, "MagoNegro")
    assertEquals(blackMage.hp, 60)
    assertEquals(blackMage.defense, 10)
    assertEquals(blackMage.weight, 5)
    assertEquals(blackMage.mana, 100)
  }

  test("A black mage starts with empty inventory") {
    assert(blackMage.inventory.isEmpty)
  }

  test("A black mage start with an empty weapon slot ") {
    assertEquals(blackMage.weaponSlot, None)
  }

  test("A black mage receives damage") {
    blackMage.receiveDamage(30)
    assertEquals(blackMage.hp, 30)
  }

  test("Health cannot go below zero") {
    blackMage.receiveDamage(150)
    assertEquals(blackMage.hp, 0)
  }

  test("A black mage can recover health") {
    blackMage.receiveDamage(50)
    blackMage.heal(20)
    assertEquals(blackMage.hp, 30)
  }

  test("Health cannot exceed maximum health") {
    blackMage.receiveDamage(20)
    blackMage.heal(100)
    assertEquals(blackMage.hp, blackMage.maxHp)
  }

  test("Negative damage and healing are ignored") {
    blackMage.receiveDamage(-20)
    assertEquals(blackMage.hp, 60)

    blackMage.receiveDamage(40)
    blackMage.heal(-20)
    assertEquals(blackMage.hp, 20)
  }
}
