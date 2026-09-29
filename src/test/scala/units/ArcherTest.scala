package cl.uchile.dcc
package units

import items.weapons.Bow
import munit.FunSuite

class ArcherTest extends FunSuite {
  var archer: Archer = _
  var bow: Bow = _

  override def beforeEach(context: BeforeEach): Unit = {
    archer = new Archer("Arquero", maxHp = 100, defense = 20, weight = 20)
    bow = new Bow(
      "Bow",
      damage = 30,
      weight = 15,
      owner = Some(archer)
    )

  }

  test("Checking archer") {
    assertEquals(archer.name, "Arquero")
    assertEquals(archer.hp, 100)
    assertEquals(archer.defense, 20)
    assertEquals(archer.weight, 20)
  }

  test("A archer is created with its given attributes") {
    val testArcher = new Archer(
      "TestArcher",
      maxHp = 120,
      defense = 50,
      weight = 20,
    )

    assertEquals(testArcher.name, "TestArcher")
    assertEquals(testArcher.maxHp, 120)
    assertEquals(testArcher.hp, 120)
    assertEquals(testArcher.defense, 50)
    assertEquals(testArcher.weight, 20)
    assertEquals(testArcher.weaponSlot, None)
    assert(testArcher.inventory.isEmpty)
  }

  test("An archer start with an empty weapon slot") {
    assertEquals(archer.weaponSlot, None)
  }

  test("An archer start with an empty inventory") {
    assert(archer.inventory.isEmpty)
  }

  test("A archer receives damage") {
    archer.receiveDamage(30)
    assertEquals(archer.hp, 70)
  }

  test("Health cannot go below zero") {
    archer.receiveDamage(150)
    assertEquals(archer.hp, 0)
  }

  test("A archer can recover health") {
    archer.receiveDamage(50)
    archer.heal(20)
    assertEquals(archer.hp, 70)
  }

  test("Health cannot exceed maximum health") {
    archer.receiveDamage(20)
    archer.heal(100)
    assertEquals(archer.hp, archer.maxHp)
  }

  test("Negative damage and healing are ignored") {
    archer.receiveDamage(-20)
    assertEquals(archer.hp, 100)

    archer.receiveDamage(40)
    archer.heal(-20)
    assertEquals(archer.hp, 60)
  }

  test("A archer without a weapon has its weight as action bar maximum") {
    assertEquals(archer.actionBarMax, 20.0)
  }

  test("A archer can equip a weapon") {
    archer.equipWeapon(bow)
    assertEquals(archer.weaponSlot, Some(bow))
  }

  test("A archer can unequip a weapon") {
    archer.equipWeapon(bow)
    archer.unequipWeapon()
    assertEquals(archer.weaponSlot, None)
  }

  test("A archer with a weapon considers the weapon weight in its action bar maximum") {
    archer.equipWeapon(bow)
    assertEquals(archer.actionBarMax, 27.5)
  }
}
