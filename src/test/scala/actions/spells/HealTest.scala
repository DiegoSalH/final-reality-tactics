package cl.uchile.dcc
package actions.spells

import units.{Enemy, Knight, WhiteMage}
import items.weapons.Staff

import cl.uchile.dcc.exceptions.{InsufficientManaException, InvalidTargetException}
import munit.FunSuite

class HealTest extends FunSuite {
  var heal: Heal = _
  var whiteMage: WhiteMage = _
  var staff: Staff = _
  override def beforeEach(context: BeforeEach): Unit = {
    heal = new Heal("Heal")
    whiteMage = new WhiteMage(
      "White Mage",
      maxHp = 60,
      defense = 10,
      weight = 5,
      maxMana = 100
    )
    staff = new Staff(
      "Staff",
      damage = 5,
      weight = 5,
      owner = None,
      magicDamage = 20
    )
  }

  test("A heal action has a name") {
    assertEquals(heal.name, "Heal")
  }

  test("A white mage can heal a character") {
    val knight = new Knight(
      "Knight",
      maxHp = 100,
      defense = 20,
      weight = 10
    )
    knight.receiveDamage(50)
    whiteMage.equipWeapon(staff)

    whiteMage.addAction(heal)
    val result = whiteMage.doAction(heal, knight)

    assert(result)
    assertEquals(knight.hp, 75)
    assertEquals(whiteMage.mana, 85)
  }

  test("A white mage cannot heal an enemy") {
    val enemy = new Enemy(
      "Enemy",
      maxHp = 100,
      defense = 10,
      weight = 10,
      attack = 20
    )
    whiteMage.equipStaff(staff)
    whiteMage.addAction(heal)

    val exception = intercept[InvalidTargetException] {
      whiteMage.doAction(heal, enemy)
    }

    assertEquals(exception.getMessage, "Heal can only target characters")

    assertEquals(enemy.hp, 100)
    assertEquals(whiteMage.mana, 100)
  }

  test("A white mage cannot cast heal without enough mana") {
    val knight = new Knight(
      "Knight",
      maxHp = 100,
      defense = 20,
      weight = 10
    )

    knight.receiveDamage(50)

    whiteMage.equipStaff(staff)
    whiteMage.spendMana(90)
    whiteMage.addAction(heal)

    val exception = intercept[InsufficientManaException] {
      whiteMage.doAction(heal, knight)
    }

    assertEquals(exception.getMessage, "Not enough mana to cast Heal")
    assertEquals(whiteMage.mana, 10)
    assertEquals(knight.hp, 50)
  }


}
