package cl.uchile.dcc
package actions

import munit.FunSuite
import units.Knight

class SourceTest extends FunSuite {
  var knight: Knight = _

  override def beforeEach(context: BeforeEach): Unit = {
    knight = new Knight(
      "Knight",
      maxHp = 100,
      defense = 20,
      weight = 10
    )
  }

  test("A game unit can be a source") {
    val source: Source = knight
    assertEquals(source, knight)
  }

  test("A source has a name") {
    val source: Source = knight
    assertEquals(source.name, "Knight")
  }

  test("A source has a list of available actions") {
    val source: Source = knight
    assert(source.actions.isEmpty)
  }

  test("A source cannot find an action it does not have") {
    val source: Source = knight
    assertEquals(source.findAction("Attack"), None)
  }
}
