package cl.uchile.dcc
package units

import munit.FunSuite

class WhiteMageTest extends munit.FunSuite {
  var whiteMage: WhiteMage = _

  override def beforeEach(context: BeforeEach): Unit = {
    whiteMage = new WhiteMage("MagoBlanco", hp = 60, defense = 10, weight = 5, mana = 100)
  }

  test("A white mage should have mana aside of standard stats") {
    assertEquals(whiteMage.name, "MagoBlanco")
    assertEquals(whiteMage.hp, 60)
    assertEquals(whiteMage.defense, 10)
    assertEquals(whiteMage.weight, 5)
    assertEquals(whiteMage.mana, 100)
  }

  test("A white mage starts with empty inventory") {
    assert(whiteMage.inventory.isEmpty)
  }
  
  test("A white mage start with an empty weapon slot ") {
    assertEquals(whiteMage.weaponSlot, None)
  }
  
  test("Two same white mages are equals") {
    val whiteMage2 = new WhiteMage("MagoBlanco", hp = 60, defense = 10, weight = 5, mana = 100)
    assertEquals(whiteMage, whiteMage2)
  }
}
