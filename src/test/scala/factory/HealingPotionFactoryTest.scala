package cl.uchile.dcc
package factory

import munit.FunSuite
import units.Knight

class HealingPotionFactoryTest extends FunSuite {
  private var factory: PotionFactory = _

  override def beforeEach(context: BeforeEach): Unit = {
    factory = new HealingPotionFactory()
  }

  test("The factory creates a healing potion with a valid name") {
    val potion = factory.createPotion()
    assertEquals(potion.name, "Healing Potion")
  }

  test("The created potion heals a character") {
    val knight = new Knight("Knight", 100, 20, 20)
    knight.receiveDamage(50)
    val potion = factory.createPotion()

    assert(potion.receiveConsume(knight))
    assertEquals(knight.hp, 70)
  }

  test("The factory creates independent potion instances") {
    val potion1 = factory.createPotion()
    val potion2 = factory.createPotion()

    assert(!(potion1 eq potion2))
  }
}
