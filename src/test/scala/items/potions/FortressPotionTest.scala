package cl.uchile.dcc
package items.potions

import munit.FunSuite

class FortressPotionTest extends munit.FunSuite {
  var potion: FortressPotion = _

  override def beforeEach(context: BeforeEach): Unit = {
    potion = new FortressPotion("Pocion de fortaleza")
  }

  test("A fortress potion should have a name") {
    assertEquals(potion.name, "Pocion de fortaleza")
  }
}
