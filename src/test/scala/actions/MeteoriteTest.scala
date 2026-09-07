package cl.uchile.dcc
package actions

import munit.FunSuite

class MeteoriteTest extends FunSuite {
  var meteoriteAction: MeteoriteTest = _

  override def beforeEach(context: BeforeEach): Unit = {
    meteoriteAction = new MeteoriteTest("Meteorite fall")
  }

  test("A meteorite action has a name") {
    assertEquals(meteoriteAction.name, "Meteorite fall")
  }
}
