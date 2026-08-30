package cl.uchile.dcc
package items.weapons

import munit.FunSuite
import units.Archer

class BowTest extends munit.FunSuite {
  var bow: Bow = _
  var archer: Archer = _

  override def beforeEach(context: BeforeEach): Unit = {
    archer = new Archer("Arquero", hp = 100, defense = 20, weight = 20)
    bow = new Bow("Arco", damage = 15, weight = 12, owner = Some(archer))
  }

  test("A bow should have name, damage, weight and an owner") {
    assertEquals(bow.name, "Arco")
    assertEquals(bow.damage, 15)
    assertEquals(bow.weight, 12)
    assertEquals(bow.owner, Some(archer))
  }
}
