package cl.uchile.dcc
package units

import items.weapons.Dagger
import munit.FunSuite

class ThiefTest extends FunSuite {
  var thief: Thief = _

  override def beforeEach(context: BeforeEach): Unit = {
    thief = new Thief("Ladron", maxHp = 100, defense = 20, weight = 20)
  }

  test("Checking thief") {
    assertEquals(thief.name, "Ladron")
    assertEquals(thief.hp, 100)
    assertEquals(thief.defense, 20)
    assertEquals(thief.weight, 20)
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

  test("A thief with a weapon considers the weapon weight in its action bar maximum") {
    val dagger = new Dagger(
      "Dagger",
      damage = 30,
      weight = 5,
      owner = Some(thief)
    )

    thief.weaponSlot = Some(dagger)
    assertEquals(thief.actionBarMax, 22.5)
  }
}
