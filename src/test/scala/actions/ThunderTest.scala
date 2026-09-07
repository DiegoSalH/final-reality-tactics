package cl.uchile.dcc
package actions

import munit.FunSuite

class ThunderTest extends FunSuite{
  var thunderAction: ThunderTest = _

  override def beforeEach(context: BeforeEach): Unit = {
    thunderAction = new ThunderTest("Thunder strike")
  }

  test("A thunder action has a name") {
    assertEquals(thunderAction.name, "Thunder strike")
  }
}
