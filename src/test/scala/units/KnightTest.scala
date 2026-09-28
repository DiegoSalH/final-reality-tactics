package cl.uchile.dcc
package units

import munit.FunSuite


class KnightTest extends FunSuite {
  var knight: Knight = _

  override def beforeEach(context: BeforeEach): Unit = {
    knight = new Knight("Caballero", maxHp = 100, defense = 20, weight = 20)
  }

  test("Checking knight") {
    assertEquals(knight.name, "Caballero")
    assertEquals(knight.hp, 100)
    assertEquals(knight.defense, 20)
    assertEquals(knight.weight, 20)
  }

  test("A knight start with an empty weapon slot") {
    assertEquals(knight.weaponSlot, None)
  }

  test("A knight start with an empty inventory") {
    assert(knight.inventory.isEmpty)
  }

  test("A knight receives damage") {
    knight.receiveDamage(30)
    assertEquals(knight.hp, 70)
  }

  test("Health cannot go below zero") {
    knight.receiveDamage(150)
    assertEquals(knight.hp, 0)
  }

  test("A knight can recover health") {
    knight.receiveDamage(50)
    knight.heal(20)
    assertEquals(knight.hp, 70)
  }

  test("Health cannot exceed maximum health") {
    knight.receiveDamage(20)
    knight.heal(100)
    assertEquals(knight.hp, knight.maxHp)
  }

  test("Negative damage and healing are ignored") {
    knight.receiveDamage(-20)
    assertEquals(knight.hp, 100)

    knight.receiveDamage(40)
    knight.heal(-20)
    assertEquals(knight.hp, 60)
  }
}
