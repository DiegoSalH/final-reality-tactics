package cl.uchile.dcc
package factory


import munit.FunSuite
import units.Knight

class FortressPotionFactoryTest extends FunSuite {
  private var factory: PotionFactory = _

  override def beforeEach(context: BeforeEach): Unit = {
    factory = new FortressPotionFactory()
  }

  test("The factory creates a fortress potion with a valid name") {
    val potion = factory.createPotion()

    assertEquals(potion.name, "Fortress Potion")
  }

  test("The created potion increases a character's defense"){
    val knight = new Knight("Knight", 100, 20, 20)
    val potion = factory.createPotion()

    assert(potion.receiveConsume(knight))
    assertEquals(knight.defense, 23)
  }

  test("The factory creates independent potion instances") {
    val potion1 = factory.createPotion()
    val potion2 = factory.createPotion()

    assert(!(potion1 eq potion2))
  }
}
