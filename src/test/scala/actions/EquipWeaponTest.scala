package cl.uchile.dcc
package actions

import munit.FunSuite
import items.weapons.{Bow, Dagger, Staff, Sword, Wand, Weapon}
import units.{Archer, BlackMage, Enemy, Knight, Thief, WhiteMage}

import exceptions.InvalidWeaponException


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
    knight.addItem(sword)
    val equip = new EquipWeapon("Equip weapon", List(sword))
    knight.addAction(equip)

    val result = knight.doAction(equip, sword)

    assert(result)
    assertEquals(knight.weaponSlot, Some(sword))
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
    intercept[InvalidWeaponException] {
      blackMage.equipSword(sword)
    }
    intercept[InvalidWeaponException] {
      whiteMage.equipSword(sword)
    }

    assert(knight.equipDagger(dagger))
    intercept[InvalidWeaponException] {
      archer.equipDagger(dagger)
    }
    assert(thief.equipDagger(dagger))
    assert(blackMage.equipDagger(dagger))
    intercept[InvalidWeaponException] {
      whiteMage.equipDagger(dagger)
    }

    assert(knight.equipBow(bow))
    assert(archer.equipBow(bow))
    intercept[InvalidWeaponException] {
      thief.equipBow(bow)
    }
    intercept[InvalidWeaponException] {
      blackMage.equipBow(bow)
    }
    assert(whiteMage.equipBow(bow))

    intercept[InvalidWeaponException] {
      knight.equipWand(wand)
    }
    assert(archer.equipWand(wand))
    intercept[InvalidWeaponException] {
      thief.equipWand(wand)
    }
    assert(blackMage.equipWand(wand))
    assert(whiteMage.equipWand(wand))

    intercept[InvalidWeaponException] {
      knight.equipStaff(staff)
    }
    intercept[InvalidWeaponException] {
      archer.equipStaff(staff)
    }
    intercept[InvalidWeaponException] {
      thief.equipStaff(staff)
    }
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

    intercept[InvalidWeaponException] {
      enemy.equipSword(sword)
    }
    intercept[InvalidWeaponException] {
      enemy.equipDagger(dagger)
    }
    intercept[InvalidWeaponException] {
      enemy.equipBow(bow)
    }
    intercept[InvalidWeaponException] {
      enemy.equipWand(wand)
    }
    intercept[InvalidWeaponException] {
      enemy.equipStaff(staff)
    }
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
    whiteMage.addItem(sword)
    whiteMage.addAction(equip)

    val exception = intercept[InvalidWeaponException] {
      whiteMage.doAction(equip, sword)
    }

    assertEquals(exception.getMessage, "White Mage cannot equip Sword")
    assertEquals(whiteMage.weaponSlot, None)
  }

  test("A character cannot ignore weapon restrictions using equipWeapon") {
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

    intercept[InvalidWeaponException] {
      whiteMage.equipWeapon(sword)
    }
    assertEquals(whiteMage.weaponSlot, None)
  }

  test("An equipped weapon remains in the inventory") {
    val knight = new Knight("Knight", 100, 20, 10)
    val sword = new Sword("Sword", 30, 10, Some(knight))
    val equip = new EquipWeapon("Equip Weapon", List(sword))
    knight.addItem(sword)
    knight.addAction(equip)
    assert(knight.doAction(equip, sword))
    assertEquals(knight.weaponSlot, Some(sword))
    assert(knight.inventory.contains(sword))
  }

  test("A character cannot equip a weapon outside its inventory") {
    val knight = new Knight("Knight", 100, 20, 10)
    val sword = new Sword("Sword", 30, 10, Some(knight))
    val equip = new EquipWeapon("Equip Weapon", List(sword))
    knight.addAction(equip)
    assert(!knight.doAction(equip, sword))
    assertEquals(knight.weaponSlot, None)
  }

  test("A character cannot equip an unavailable weapon") {
    val knight = new Knight("Knight", 100, 20, 10)
    val sword = new Sword("Sword", 30, 10, Some(knight))
    val equip = new EquipWeapon("Equip Weapon", List.empty)
    knight.addItem(sword)
    knight.addAction(equip)
    assert(!knight.doAction(equip, sword))
    assertEquals(knight.weaponSlot, None)
  }

  test("A failed equip action preserves the previously equipped weapon") {
    val knight = new Knight("Knight", 100, 20, 10)
    val sword = new Sword("Sword", 30, 10, Some(knight))
    val dagger = new Dagger("Dagger", 15, 5, Some(knight))
    knight.addItem(sword)
    knight.equipWeapon(sword)
    val equip = new EquipWeapon("Equip Weapon", List(dagger))
    knight.addAction(equip)
    assert(!knight.doAction(equip, dagger))
    assertEquals(knight.weaponSlot, Some(sword))
  }
}