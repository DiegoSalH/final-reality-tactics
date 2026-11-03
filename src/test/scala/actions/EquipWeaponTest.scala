package cl.uchile.dcc
package actions

import munit.FunSuite
import items.weapons.{Bow, Dagger, Staff, Sword, Wand, Weapon}
import units.{Archer, BlackMage, Enemy, Knight, Thief, WhiteMage}

import cl.uchile.dcc.exceptions.InvalidWeaponException

import scala.collection.mutable.ArrayBuffer

class EquipWeaponTest extends FunSuite {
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

  test("Characters can only equip their allowed weapon types") {
    val knight = new Knight("Knight", 100, 20, 10)
    val archer = new Archer("Archer", 100, 20, 10)
    val thief = new Thief("Thief", 100, 20, 10)
    val blackMage = new BlackMage("Black Mage", 60, 10, 5, 100)
    val whiteMage = new WhiteMage("White Mage", 60, 10, 5, 100)

    val sword = new Sword("Sword", 20, 5, None)
    val dagger = new Dagger("Dagger", 15, 3, None)
    val bow = new Bow("Bow", 18, 7, None)
    val wand = new Wand("Wand", 5, 2, None, 20)
    val staff = new Staff("Staff", 7, 8, None, 30)

    // Siguiendo el enunciado del proyecto (tabla)
    assert(knight.equipSword(sword))
    assert(archer.equipSword(sword))
    assert(thief.equipSword(sword))
    assert(!blackMage.equipSword(sword))
    assert(!whiteMage.equipSword(sword))

    assert(knight.equipDagger(dagger))
    assert(!archer.equipDagger(dagger))
    assert(thief.equipDagger(dagger))
    assert(blackMage.equipDagger(dagger))
    assert(!whiteMage.equipDagger(dagger))

    assert(knight.equipBow(bow))
    assert(archer.equipBow(bow))
    assert(!thief.equipBow(bow))
    assert(!blackMage.equipBow(bow))
    assert(whiteMage.equipBow(bow))

    assert(!knight.equipWand(wand))
    assert(archer.equipWand(wand))
    assert(!thief.equipWand(wand))
    assert(blackMage.equipWand(wand))
    assert(whiteMage.equipWand(wand))

    assert(!knight.equipStaff(staff))
    assert(!archer.equipStaff(staff))
    assert(!thief.equipStaff(staff))
    assert(blackMage.equipStaff(staff))
    assert(whiteMage.equipStaff(staff))
  }

  test("An enemy cannot equip any weapon") {
    val enemy = new Enemy(
      "Enemy",
      maxHp = 100,
      defense = 10,
      weight = 10,
      attack = 20
    )

    val sword = new Sword("Sword", 20, 5, None)
    val dagger = new Dagger("Dagger", 15, 3, None)
    val bow = new Bow("Bow", 18, 7, None)
    val wand = new Wand("Wand", 5, 2, None, 20)
    val staff = new Staff("Staff", 7, 8, None, 30)

    assert(!enemy.equipSword(sword))
    assert(!enemy.equipDagger(dagger))
    assert(!enemy.equipBow(bow))
    assert(!enemy.equipWand(wand))
    assert(!enemy.equipStaff(staff))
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

    val exception = intercept[InvalidWeaponException] {
      whiteMage.doAction(equip, sword)
    }

    assertEquals(exception.getMessage, "White mage cannot equip Sword")
    assertEquals(whiteMage.weaponSlot, None)
  }
}