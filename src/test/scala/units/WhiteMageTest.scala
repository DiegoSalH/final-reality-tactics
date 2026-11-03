package cl.uchile.dcc
package units

import items.weapons.{Staff, Sword}

import cl.uchile.dcc.exceptions.InvalidWeaponException
import munit.FunSuite

class WhiteMageTest extends FunSuite {
  var whiteMage: WhiteMage = _
  var staff: Staff = _

  override def beforeEach(context: BeforeEach): Unit = {
    whiteMage = new WhiteMage("MagoBlanco", maxHp = 60, defense = 10, weight = 5, maxMana = 100)
    staff = new Staff(
      "Staff",
      damage = 5,
      weight = 10,
      owner = Some(whiteMage),
      magicDamage = 30
    )
  }

  test("A white mage should have mana aside of standard stats") {
    assertEquals(whiteMage.name, "MagoBlanco")
    assertEquals(whiteMage.hp, 60)
    assertEquals(whiteMage.defense, 10)
    assertEquals(whiteMage.weight, 5)
    assertEquals(whiteMage.maxMana, 100)
    assertEquals(whiteMage.mana, 100)
  }

  test("A white mage is created with its given attributes") {
    val whiteMageTest = new WhiteMage(
      "TestWhiteMage",
      maxHp = 70,
      defense = 10,
      weight = 10,
      maxMana = 150
    )

    assertEquals(whiteMageTest.name, "TestWhiteMage")
    assertEquals(whiteMageTest.maxHp, 70)
    assertEquals(whiteMageTest.hp, 70)
    assertEquals(whiteMageTest.defense, 10)
    assertEquals(whiteMageTest.weight, 10)
    assertEquals(whiteMageTest.maxMana, 150)
    assertEquals(whiteMageTest.mana, 150)
    assertEquals(whiteMageTest.weaponSlot, None)
    assert(whiteMageTest.inventory.isEmpty)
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

  test("A white mage without a weapon has its weight as action bar maximum") {
    assertEquals(whiteMage.actionBarMax, 5.0)
  }

  test("A white mage can equip a weapon") {
    whiteMage.equipWeapon(staff)
    assertEquals(whiteMage.weaponSlot, Some(staff))
  }

  test("A white mage can unequip a weapon") {
    whiteMage.equipWeapon(staff)
    whiteMage.unequipWeapon()
    assertEquals(whiteMage.weaponSlot, None)
  }

  test("A white mage with a weapon considers the weapon weight in its action bar maximum") {
    whiteMage.equipWeapon(staff)
    assertEquals(whiteMage.actionBarMax, 10.0)
  }

  test("A white mage cannot start with an incompatible weapon") {
    val sword = new Sword(
      "Sword",
      damage = 30,
      weight = 10,
      owner = None
    )

    val exception = intercept[InvalidWeaponException] {
      new WhiteMage(
        "White Mage",
        maxHp = 60,
        defense = 10,
        weight = 5,
        maxMana = 100,
        initialWeaponSlot = Some(sword)
      )
    }
    assertEquals(exception.getMessage, "White Mage cannot equip Sword")
  }

  test("A white mage can start with a compatible weapon") {
    val staff = new Staff(
      "Staff",
      damage = 5,
      weight = 10,
      owner = None,
      magicDamage = 30
    )
    val whiteMage = new WhiteMage(
      "White Mage",
      maxHp = 60,
      defense = 10,
      weight = 5,
      maxMana = 100,
      initialWeaponSlot = Some(staff)
    )
    assertEquals(whiteMage.weaponSlot, Some(staff))


  }

}
