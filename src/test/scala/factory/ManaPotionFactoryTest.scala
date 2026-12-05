package cl.uchile.dcc
package factory

import munit.FunSuite
import units.BlackMage

class ManaPotionFactoryTest extends FunSuite {
  private var factory: PotionFactory = _

  override def beforeEach(context: BeforeEach): Unit = {
    factory = new ManaPotionFactory()
  }

  test("The factory creates a mana potion with a valid name") {
    val potion = factory.createPotion()
    assertEquals(potion.name, "Mana Potion")
  }

  test("The created potion restores a magical character's mana") {
    val blackMage = new BlackMage("BlackMage", 100, 20, 20, 100)
    blackMage.spendMana(50)
    val potion = factory.createPotion()
    
    assert(potion.receiveConsume(blackMage))
    assertEquals(blackMage.mana, 80)
  }

  test("The factory creates independent potion instances") {
    val potion1 = factory.createPotion()
    val potion2 = factory.createPotion()

    assert(!(potion1 eq potion2))
  }
}
