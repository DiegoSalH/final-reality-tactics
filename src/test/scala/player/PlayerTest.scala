package cl.uchile.dcc
package player

import units.GameUnit, units.Enemy
import munit.FunSuite
import scala.collection.mutable.ArrayBuffer

class PlayerTest extends FunSuite {
  var player: Player = _
  var unitsList: ArrayBuffer[GameUnit] = _

  override def beforeEach(context: BeforeEach): Unit = {
    unitsList = ArrayBuffer[GameUnit]()
    player = new Player(unitsList)
  }

  test("A player has a list of units") {
    assertEquals(player.unitList, unitsList)
  }

  test("A player with no units is defeated") {
    assert(player.isDefeated)
  }
  test("A player with units is not defeated") {
    unitsList += new Enemy(
      "Enemy",
      maxHp = 100,
      defense = 10,
      weight = 10,
      attack = 20
    )
    assert(!player.isDefeated)
  }
    
}
