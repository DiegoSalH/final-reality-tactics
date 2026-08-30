package cl.uchile.dcc
package items.potions

import munit.FunSuite

class ManaPotionTest extends munit.FunSuite {
  var potion: ManaPotion = _

  override def beforeEach(context: BeforeEach): Unit = {
    potion = new ManaPotion("Pocion de mana")
  }
  
  test("A mana potion should have a name") {
    assertEquals(potion.name, "Pocion de mana")
  }
}
