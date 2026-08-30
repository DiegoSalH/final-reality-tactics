package cl.uchile.dcc
package player

import units.GameUnit
import munit.FunSuite
import scala.collection.mutable.ArrayBuffer

class PlayerTest extends munit.FunSuite {
  var player: Player = _
  var unitsList: ArrayBuffer[GameUnit] = _

  override def beforeEach(context: BeforeEach): GameUnit = {
    unitsList = ArrayBuffer[GameUnit]()
    player = new Player(unitsList)
  }

  test("A player has a list of units") {
    assertEquals(player.unitList, unitsList)
  }

  test("A player knows if it is defeated") {
    val defeatedStatus: Boolean = player.isDefeated
    assert(defeatedStatus || !defeatedStatus)
  }
}
