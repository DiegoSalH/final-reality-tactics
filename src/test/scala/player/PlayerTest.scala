package cl.uchile.dcc
package player

import units.Enemy
import munit.FunSuite
import observer.{Observer, Subject}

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

  test("A player keeps a unit that survives damage") {
    enemy.receiveDamage(30)

    assertEquals(playerWithUnits.unitList, List(enemy))
    assert(!playerWithUnits.isDefeated)
  }

  test("A player removes a defeated unit") {
    enemy.receiveDamage(100)

    assert(playerWithUnits.unitList.isEmpty)
    assert(playerWithUnits.isDefeated)
  }

  test("A player is not defeated while other units remain alive") {
    val enemy2 = new Enemy("Enemy2",
      maxHp = 100,
      defense = 10,
      weight = 10,
      attack = 20
    )

    val player = new Player(List(enemy, enemy2))

    enemy.receiveDamage(100)

    assertEquals(player.unitList, List(enemy2))
    assert(!player.isDefeated)

    enemy2.receiveDamage(100)

    assert(player.unitList.isEmpty)
    assert(player.isDefeated)
  }

  private class TestPlayerObserver extends Observer[Player] {

    var defeatedPlayers: List[Player] = Nil

    override def update(subject: Subject[Player], event: Player): Unit = {
      defeatedPlayers = defeatedPlayers :+ event
    }
  }

  test("A player notifies observers when defeated") {
    val observer = new TestPlayerObserver
    playerWithUnits.attach(observer)
    enemy.receiveDamage(100)

    assertEquals(
      observer.defeatedPlayers,
      List(playerWithUnits)
    )
  }

  test("A player does not notify while other units remain alive") {
    val enemy2 = new Enemy("Enemy2",
      maxHp = 100,
      defense = 10,
      weight = 10,
      attack = 20
    )

    val player = new Player(List(enemy, enemy2))
    val observer = new TestPlayerObserver

    player.attach(observer)
    enemy.receiveDamage(100)
    assert(observer.defeatedPlayers.isEmpty)
    enemy2.receiveDamage(100)

    assertEquals(observer.defeatedPlayers, List(player))
  }

  test("A defeated player does not notify observers again") {
    val observer = new TestPlayerObserver
    playerWithUnits.attach(observer)
    enemy.receiveDamage(100)
    enemy.receiveDamage(100)

    assertEquals(observer.defeatedPlayers, List(playerWithUnits))
  }

}
