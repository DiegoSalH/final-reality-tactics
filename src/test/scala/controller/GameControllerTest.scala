package cl.uchile.dcc
package controller

import munit.FunSuite
import combat.TurnScheduler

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
  
}
