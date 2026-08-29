package cl.uchile.dcc
package items.weapons

import munit.FunSuite
import units.Knight

class DaggerTest extends munit.FunSuite {
  var dagger: Dagger = _
  var knight: Knight = _

  override def beforeEach(context: BeforeEach): Unit = {
    knight = new Knight("Caballero", hp = 100, defense = 20, weight = 20)
    dagger = new Dagger("Daga", attack = 20, weight = 5, owner = knight)
  }

  test("A dagger should have name, attack, weight and an owner") {
    assertEquals(dagger.name, "Daga")
    assertEquals(dagger.attack, 20)
    assertEquals(dagger.weight, 5)
    assertEquals(dagger.owner, knight)
  }
}
