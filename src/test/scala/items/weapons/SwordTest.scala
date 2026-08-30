package cl.uchile.dcc
package items.weapons

import munit.FunSuite
import units.Knight

class SwordTest extends munit.FunSuite {
  var sword: Sword = _
  var knight: Knight = _

  override def beforeEach(context: BeforeEach): Unit = {
    knight = new Knight("Caballero", hp = 100, defense = 20, weight = 20)
    sword = new Sword("Espada", damage = 30, weight = 10, owner = Some(knight))
  }

  test("A sword should have name, damage, weight and an owner") {
    assertEquals(sword.name, "Espada")
    assertEquals(sword.damage, 30)
    assertEquals(sword.weight, 10)
    assertEquals(sword.owner, Some(knight))
  }
  
}
