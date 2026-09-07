package cl.uchile.dcc
package actions.spells

import munit.FunSuite

class HealTest extends FunSuite {
  var healAction: Heal = _

  override def beforeEach(context: BeforeEach): Unit = {
    healAction = new Heal("Major heal")
  }

  test("A heal action has a name") {
    assertEquals(healAction.name, "Major heal")
  }
}
