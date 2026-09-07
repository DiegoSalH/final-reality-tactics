package cl.uchile.dcc
package actions.spells

import munit.FunSuite

class PurifyTest extends FunSuite {
  var purifyAction: Purify = _

  override def beforeEach(context: BeforeEach): Unit = {
    purifyAction = new Purify("Purify")
  }

  test("A purify action has a name") {
    assertEquals(purifyAction.name, "Purify")
  }
}