package cl.uchile.dcc
package units

import munit.FunSuite

class ThiefTest extends munit.FunSuite {
  var thief: Thief = _

  override def beforeEach(context: BeforeEach): Unit = {
    thief = new Thief("Ladron", hp = 100, defense = 20, weight = 20)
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

  test("Two same thiefs are equals") {
    val thief2 = new Thief("Ladron", hp = 100, defense = 20, weight = 20)
    assertEquals(thief, thief2)
  }
}
