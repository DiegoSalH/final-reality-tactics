package cl.uchile.dcc
package actions

import munit.FunSuite
import items.potions.Potion
import scala.collection.mutable.ArrayBuffer

class ConsumePotionTest extends FunSuite {
  var consumeAction: ConsumePotion = _
  var itemsList: ArrayBuffer[Potion] = _

  override def beforeEach(context: BeforeEach): Unit = {
    itemsList = ArrayBuffer[Potion]()
    consumeAction = new ConsumePotion("Drink health potion", itemsList)
  }

  test("A consume potion action has a name and an item list") {
    assertEquals(consumeAction.name, "Drink health potion")
    assertEquals(consumeAction.items, itemsList)
  }
}
