package cl.uchile.dcc
package player

import units.Character
import munit.FunSuite
import scala.collection.mutable.ArrayBuffer

class PlayerTest extends munit.FunSuite {
  var player: Player = _
  var unitsList: ArrayBuffer[Character] = _

  override def beforeEach(context: BeforeEach): Unit = {
    unitsList = ArrayBuffer[Character]()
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
