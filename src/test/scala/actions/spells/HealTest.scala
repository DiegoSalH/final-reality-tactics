package cl.uchile.dcc
package actions.spells

import units.{Knight, WhiteMage}

import items.weapons.Staff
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


}
