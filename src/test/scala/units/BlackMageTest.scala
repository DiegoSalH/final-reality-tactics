package cl.uchile.dcc
package units

import munit.FunSuite

class BlackMageTest extends munit.FunSuite {
  var blackMage: BlackMage = _

  override def beforeEach(context: BeforeEach): Unit = {
    blackMage = new BlackMage("MagoNegro", hp = 60, defense = 10, weight = 5, mana = 100)
  }

  test("A black mage should have mana aside of standard stats") {
    assertEquals(blackMage.name, "MagoNegro")
    assertEquals(blackMage.hp, 60)
    assertEquals(blackMage.defense, 10)
    assertEquals(blackMage.weight, 5)
    assertEquals(blackMage.mana, 100)
  }

  test("A black mage starts with empty inventory") {
    assert(blackMage.inventory.isEmpty)
  }

  test("A black mage start with an empty weapon slot ") {
    assertEquals(blackMage.weaponSlot, None)
  }

  test("Two same black mages are equals") {
    val blackMage2 = new BlackMage("MagoNegro", hp = 60, defense = 10, weight = 5, mana = 100)
    assertEquals(blackMage, blackMage2)
  }
}
