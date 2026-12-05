package cl.uchile.dcc
package units

import munit.FunSuite
import items.weapons.Sword
import items.potions.HealingPotion

class KnightTest extends FunSuite {
  var knight: Knight = _
  var sword: Sword = _

  override def beforeEach(context: BeforeEach): Unit = {
    knight = new Knight("Caballero", maxHp = 100, defense = 20, weight = 20)
    sword = new Sword(
      "Sword",
      damage = 30,
      weight = 10,
      owner = Some(knight)
    )
  }

  test("Checking knight") {
    assertEquals(knight.name, "Caballero")
    assertEquals(knight.hp, 100)
    assertEquals(knight.maxHp, 100)
    assertEquals(knight.defense, 20)
    assertEquals(knight.weight, 20)
  }

  test("A knight is created with its given attributes") {
    val testKnight = new Knight(
      "TestKnight",
      maxHp = 120,
      defense = 50,
      weight = 20,
    )

    assertEquals(testKnight.name, "TestKnight")
    assertEquals(testKnight.maxHp, 120)
    assertEquals(testKnight.hp, 120)
    assertEquals(testKnight.defense, 50)
    assertEquals(testKnight.weight, 20)
    assertEquals(testKnight.weaponSlot, None)
    assert(testKnight.inventory.isEmpty)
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

  test("A knight without a weapon has its weight as action bar maximum") {
    assertEquals(knight.actionBarMax, 20.0)
  }

  test("A knight can equip a weapon") {
    knight.equipWeapon(sword)
    assertEquals(knight.weaponSlot, Some(sword))
  }

  test("A knight can unequip a weapon") {
    knight.equipWeapon(sword)
    knight.unequipWeapon()
    assertEquals(knight.weaponSlot, None)
  }

  test("A knight with a weapon considers the weapon weight in its action bar maximum") {
    knight.equipWeapon(sword)
    assertEquals(knight.actionBarMax, 25.0)
  }

  test("A character can add a weapon to its inventory") {
    knight.addItem(sword)
    assertEquals(knight.inventory, List(sword))
  }

  test("A character can add a potion to its inventory") {
    val potion = new HealingPotion("Healing Potion")
    knight.addItem(potion)

    assertEquals(knight.inventory, List(potion))
  }

  test("A character can hold multiple items in its inventory") {
    val potion = new HealingPotion("Healing Potion")
    knight.addItem(sword)
    knight.addItem(potion)

    assertEquals(knight.inventory, List(sword, potion))
  }

  test("Adding a weapon to the inventory does not equip it") {
    knight.addItem(sword)

    assertEquals(knight.weaponSlot, None)
  }
}
