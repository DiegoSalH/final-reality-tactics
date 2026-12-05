package cl.uchile.dcc
package factory

import munit.FunSuite
import units.BlackMage

class MagicStrengthPotionFactoryTest extends FunSuite {
  private var factory: PotionFactory = _

  override def beforeEach(context: BeforeEach): Unit = {
    factory = new MagicStrengthPotionFactory()
  }

  test("The factory creates a magic strength potion with a valid name") {
    val potion = factory.createPotion()
    assertEquals(potion.name, "Magic Strength Potion")
  }

  test("The created potion activates the magic strength bonus") {
    val blackMage = new BlackMage("BlackMage", 100, 20, 20, 100)
    val potion = factory.createPotion()

    assert(!blackMage.magicStrengthActive)
    assert(potion.receiveConsume(blackMage))
    assert(blackMage.magicStrengthActive)
  }

  test("The factory creates independent potion instances") {
    val potion1 = factory.createPotion()
    val potion2 = factory.createPotion()

    assert(!(potion1 eq potion2))
  }
}
