package cl.uchile.dcc
package actions

import munit.FunSuite

class MoveTest extends FunSuite {
  var moveAction: Move = _

  override def beforeEach(context: BeforeEach): Unit = {
    moveAction = new Move("Move to Panel X")
  }

  test("A move action has a name") {
    assertEquals(moveAction.name, "Move to Panel X")
  }
}
