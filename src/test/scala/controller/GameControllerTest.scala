package cl.uchile.dcc
package controller

import munit.FunSuite
import combat.TurnScheduler
import units.Enemy

import actions.Attack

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

  test("The controller can get the current unit available actions") {
    val enemy = new Enemy(
      "Enemy",
      maxHp = 100,
      defense = 10,
      weight = 10,
      attack = 20
    )

    val attack = new Attack("Attack")
    enemy.addAction(attack)

    turnScheduler.addUnit(enemy)
    turnScheduler.increaseActionBars(10.0)
    gameController.selectNextUnit()
    assertEquals(gameController.availableActions, List(attack))
  }

  test("The controller has no available actions without a current unit") {
    assertEquals(gameController.availableActions, Nil)
  }

  test("A successful action ends the current turn") {
    val attacker = new Enemy(
      "Attacker",
      maxHp = 100,
      defense = 10,
      weight = 10,
      attack = 20
    )

    val target = new Enemy(
      "Target",
      maxHp = 100,
      defense = 10,
      weight = 10,
      attack = 10
    )

    val attack = new Attack("Attack")
    attacker.addAction(attack)
    turnScheduler.addUnit(attacker)
    turnScheduler.increaseActionBars(10.0)
    gameController.selectNextUnit()
    val result = gameController.executeAction(attack, target)

    assert(result)
    assertEquals(target.hp, 80)
    assertEquals(turnScheduler.actionBar(attacker), Some(0.0))
    assertEquals(gameController.currentUnit, None)
  }
}
