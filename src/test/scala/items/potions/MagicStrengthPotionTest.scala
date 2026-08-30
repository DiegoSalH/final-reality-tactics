package cl.uchile.dcc
package items.potions

import munit.FunSuite

class MagicStrengthPotionTest extends munit.FunSuite {
  var potion: MagicStrengthPotion = _

  override def beforeEach(context: BeforeEach): Unit = {
    potion = new MagicStrengthPotion("Pocion de fuerza magica")
  }

  test("A magic strength potion should have a name") {
    assertEquals(potion.name, "Pocion de fuerza magica")
  }
}
