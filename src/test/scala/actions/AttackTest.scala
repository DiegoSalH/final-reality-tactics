package cl.uchile.dcc
package actions

import munit.FunSuite

class AttackTest extends FunSuite {
  var attackAction: Attack = _

  override def beforeEach(context: BeforeEach): Unit = {
    attackAction = new Attack("Golpe")
  }

  test("An attack should have a name") {
    assertEquals(attackAction.name, "Golpe")
  }
}
