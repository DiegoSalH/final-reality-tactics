package cl.uchile.dcc
package actions

import munit.FunSuite

class Thunder extends FunSuite{
  var thunderAction: Thunder = _

  override def beforeEach(context: BeforeEach): Unit = {
    thunderAction = new Thunder("Thunder strike")
  }

  test("A thunder action has a name") {
    assertEquals(thunderAction.name, "Thunder Strike")
  }
}
