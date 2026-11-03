package cl.uchile.dcc
package controller

import munit.FunSuite
import combat.TurnScheduler

import units.Enemy

class GameControllerTest extends FunSuite {
  var turnScheduler: TurnScheduler = _
  var gameController: GameController = _

  override def beforeEach(context: BeforeEach): Unit = {
    turnScheduler = new TurnScheduler()
    gameController = new GameController(turnScheduler)
  }

  test("A game controller starts without a current unit") {
    assertEquals(gameController.currentUnit, None)
  }

  test("The controller can select the next unit") {
    val enemy = new Enemy(
      "Enemy",
      maxHp = 100,
      defense = 10,
      weight = 10,
      attack = 20
    )

    turnScheduler.addUnit(enemy)
    turnScheduler.increaseActionBars(10.0)

    gameController.selectNextUnit()
    assertEquals(gameController.currentUnit, Some(enemy))
    
  }
}
