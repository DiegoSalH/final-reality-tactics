package cl.uchile.dcc
package controller

import munit.FunSuite
import combat.TurnScheduler
import units.{Enemy, Knight}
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
    assertEquals(gameController.availableCurrentUnitActions, List(attack))
  }

  test("The controller has no available actions without a current unit") {
    assertEquals(gameController.availableCurrentUnitActions, Nil)
  }

  test("The controller can get the available actions of a specific unit") {
    val enemy = new Enemy(
      "Enemy",
      maxHp = 100,
      defense = 10,
      weight = 10,
      attack = 20
    )
    val attack = new Attack("Attack")
    enemy.addAction(attack)
    assertEquals(gameController.availableActions(enemy), List(attack))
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
    assertEquals(target.hp, 90)
    assertEquals(turnScheduler.actionBar(attacker), Some(0.0))
    assertEquals(gameController.currentUnit, None)
  }

  test("A failed action does not end the current turn") {
    val knight = new Knight(
      "Knight",
      maxHp = 100,
      defense = 20,
      weight = 10
    )

    val enemy = new Enemy(
      "Enemy",
      maxHp = 100,
      defense = 10,
      weight = 10,
      attack = 10
    )

    val attack = new Attack("Attack")
    knight.addAction(attack)
    turnScheduler.addUnit(knight)
    turnScheduler.increaseActionBars(10.0)
    gameController.selectNextUnit()

    val result = gameController.executeAction(attack, enemy)

    assert(!result)
    assertEquals(enemy.hp, 100)
    assertEquals(turnScheduler.actionBar(knight), Some(10.0))
    assertEquals(gameController.currentUnit, Some(knight))
  }

  test("The controller can reset the game state") {
    val enemy = new Enemy(
      "Enemy",
      maxHp = 100,
      defense = 10,
      weight = 10,
      attack = 10
    )

    turnScheduler.addUnit(enemy)
    turnScheduler.increaseActionBars(10.0)
    gameController.selectNextUnit()

    assertEquals(gameController.currentUnit, Some(enemy))
    assertEquals(turnScheduler.actionBar(enemy), Some(10.0))

    gameController.reset()
    assertEquals(gameController.currentUnit, None)
    assertEquals(turnScheduler.actionBar(enemy), Some(0.0))
  }

  test("The controller advances action bars until a unit is ready") {
    val enemy = new Enemy(
      "Enemy",
      maxHp = 100,
      defense = 10,
      weight = 5,
      attack = 20
    )
    turnScheduler.addUnit(enemy)
    gameController.selectNextUnit()
    assertEquals(gameController.currentUnit, Some(enemy))
    assert(turnScheduler.actionBar(enemy).get >= enemy.actionBarMax)
  }

  test("The controller selects the unit that completes its action bar first") {
    val enemy1 = new Enemy(
      "Enemy 1",
      maxHp = 100,
      defense = 10,
      weight = 5,
      attack = 20
    )

    val enemy2 = new Enemy(
      "Enemy 2",
      maxHp = 100,
      defense = 10,
      weight = 8,
      attack = 20
    )
    turnScheduler.addUnit(enemy1)
    turnScheduler.addUnit(enemy2)

    gameController.selectNextUnit()
    assertEquals(gameController.currentUnit, Some(enemy1))
    assertEquals(turnScheduler.actionBar(enemy1), Some(5.0))
    assertEquals(turnScheduler.actionBar(enemy2), Some(5.0))
  }

  test("The controller selects the unit with the highest action bar excess") {
    val enemy1 = new Enemy(
      "Enemy 1",
      maxHp = 100,
      defense = 10,
      weight = 5,
      attack = 20
    )
    val enemy2 = new Enemy(
      "Enemy 2",
      maxHp = 100,
      defense = 10,
      weight = 8,
      attack = 20
    )
    turnScheduler.addUnit(enemy1)
    turnScheduler.addUnit(enemy2)
    val controller = new GameController(
      turnScheduler,
      actionBarStep = 10.0
    )
    controller.selectNextUnit()
    assertEquals(turnScheduler.actionBar(enemy1), Some(10.0))
    assertEquals(turnScheduler.actionBar(enemy2), Some(10.0))
    assertEquals(controller.currentUnit, Some(enemy1))
  }

  test("A defeated unit is removed from combat") {
    val attacker = new Enemy(
      "Attacker",
      maxHp = 100,
      defense = 10,
      weight = 10,
      attack = 50
    )

    val target = new Enemy(
      "Target",
      maxHp = 30,
      defense = 10,
      weight = 10,
      attack = 10
    )

    val attack = new Attack("Attack")
    attacker.addAction(attack)
    turnScheduler.addUnit(attacker)
    turnScheduler.addUnit(target)
    turnScheduler.increaseActionBars(10.0)
    gameController.selectNextUnit()

    val result = gameController.executeAction(attack, target)
    assert(result)
    assertEquals(target.hp, 0)
    assert(!turnScheduler.units.contains(target))
  }
}
