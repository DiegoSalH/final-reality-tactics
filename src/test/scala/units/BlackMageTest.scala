package cl.uchile.dcc
package units

import items.weapons.Staff
import munit.FunSuite

class BlackMageTest extends FunSuite {
  var blackMage: BlackMage = _
  var staff: Staff = _

  override def beforeEach(context: BeforeEach): Unit = {
    blackMage = new BlackMage("MagoNegro", maxHp = 60, defense = 10, weight = 5, maxMana = 100)
    staff = new Staff(
      "Staff",
      damage = 5,
      weight = 10,
      owner = Some(blackMage),
      magicDamage = 30
    )
  }

  test("A black mage should have mana aside of standard stats") {
    assertEquals(blackMage.name, "MagoNegro")
    assertEquals(blackMage.hp, 60)
    assertEquals(blackMage.defense, 10)
    assertEquals(blackMage.weight, 5)
    assertEquals(blackMage.maxMana, 100)
    assertEquals(blackMage.mana, 100)
  }

  test("A black mage is created with its given attributes") {
    val blackMageTest = new BlackMage(
      "TestBlackMage",
      maxHp = 70,
      defense = 10,
      weight = 10,
      maxMana = 150
    )

    assertEquals(blackMageTest.name, "TestBlackMage")
    assertEquals(blackMageTest.maxHp, 70)
    assertEquals(blackMageTest.hp, 70)
    assertEquals(blackMageTest.defense, 10)
    assertEquals(blackMageTest.weight, 10)
    assertEquals(blackMageTest.maxMana, 150)
    assertEquals(blackMageTest.mana, 150)
    assertEquals(blackMageTest.weaponSlot, None)
    assert(blackMageTest.inventory.isEmpty)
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

  test("A black mage without a weapon has its weight as action bar maximum") {
    assertEquals(blackMage.actionBarMax, 5.0)
  }

  test("A black mage  can equip a weapon") {
    blackMage.equipWeapon(staff)
    assertEquals(blackMage.weaponSlot, Some(staff))
  }

  test("A black mage  can unequip a weapon") {
    blackMage.equipWeapon(staff)
    blackMage.unequipWeapon()
    assertEquals(blackMage.weaponSlot, None)
  }

  test("A black mage with a weapon considers the weapon weight in its action bar maximum") {
    blackMage.equipWeapon(staff)
    assertEquals(blackMage.actionBarMax, 10.0)
  }
}
