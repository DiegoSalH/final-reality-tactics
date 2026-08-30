package cl.uchile.dcc
package items.potions

import munit.FunSuite

class HealingPotionTest extends munit.FunSuite {
  var potion: HealingPotion = _

  override def beforeEach(context: BeforeEach): Unit = {
    potion = new HealingPotion("Pocion de curacion")
  }

  test("A healing potion should have a name") {
    assertEquals(potion.name, "Pocion de curacion")
  }
}
