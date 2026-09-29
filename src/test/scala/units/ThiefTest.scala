package cl.uchile.dcc
package units

import items.weapons.Dagger
import munit.FunSuite

class ThiefTest extends FunSuite {
  var thief: Thief = _
  var dagger: Dagger = _

  override def beforeEach(context: BeforeEach): Unit = {
    thief = new Thief("Ladron", maxHp = 100, defense = 20, weight = 20)
    dagger = new Dagger(
      "Dagger",
      damage = 30,
      weight = 5,
      owner = Some(thief)
    )
  }

  test("Checking thief") {
    assertEquals(thief.name, "Ladron")
    assertEquals(thief.hp, 100)
    assertEquals(thief.defense, 20)
    assertEquals(thief.weight, 20)
  }

  test("A thief is created with its given attributes") {
    val testThief = new Thief(
      "TestThief",
      maxHp = 120,
      defense = 50,
      weight = 20,
    )

    assertEquals(testThief.name, "TestThief")
    assertEquals(testThief.maxHp, 120)
    assertEquals(testThief.hp, 120)
    assertEquals(testThief.defense, 50)
    assertEquals(testThief.weight, 20)
    assertEquals(testThief.weaponSlot, None)
    assert(testThief.inventory.isEmpty)
  }

  test("A thief start with an empty weapon slot") {
    assertEquals(thief.weaponSlot, None)
  }

  test("A thief start with an empty inventory") {
    assert(thief.inventory.isEmpty)
  }

  test("A thief receives damage") {
    thief.receiveDamage(30)
    assertEquals(thief.hp, 70)
  }

  test("Health cannot go below zero") {
    thief.receiveDamage(150)
    assertEquals(thief.hp, 0)
  }

  test("A thief can recover health") {
    thief.receiveDamage(50)
    thief.heal(20)
    assertEquals(thief.hp, 70)
  }

  test("Health cannot exceed maximum health") {
    thief.receiveDamage(20)
    thief.heal(100)
    assertEquals(thief.hp, thief.maxHp)
  }

  test("Negative damage and healing are ignored") {
    thief.receiveDamage(-20)
    assertEquals(thief.hp, 100)

    thief.receiveDamage(40)
    thief.heal(-20)
    assertEquals(thief.hp, 60)
  }

  test("A thief without a weapon has its weight as action bar maximum") {
    assertEquals(thief.actionBarMax, 20.0)
  }

  test("A thief can equip a weapon") {
    thief.equipWeapon(dagger)
    assertEquals(thief.weaponSlot, Some(dagger))
  }

  test("A archer can unequip a weapon") {
    thief.equipWeapon(dagger)
    thief.unequipWeapon()
    assertEquals(thief.weaponSlot, None)
  }

  test("A thief with a weapon considers the weapon weight in its action bar maximum") {
    thief.equipWeapon(dagger)
    assertEquals(thief.actionBarMax, 22.5)
  }
}
