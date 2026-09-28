package cl.uchile.dcc
package player

import units.Enemy
import munit.FunSuite

class PlayerTest extends FunSuite {
  var player: Player = _
  var enemy: Enemy = _
  var playerWithUnits: Player = _

  override def beforeEach(context: BeforeEach): Unit = {
    player = new Player()
    enemy = new Enemy(
      "Enemy",
      maxHp = 100,
      defense = 10,
      weight = 10,
      attack = 20
    )
    playerWithUnits = new Player(List(enemy))
  }

  test("A player start with the given units") {
    assertEquals(playerWithUnits.unitList, List(enemy))
  }

  test("A player with no units is defeated") {
    assert(player.isDefeated)
  }

  test("A player with units is not defeated") {
    assert(!playerWithUnits.isDefeated)
  }
    
}
