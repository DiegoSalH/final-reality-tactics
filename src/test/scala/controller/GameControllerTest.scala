package cl.uchile.dcc
package controller

import munit.FunSuite
import combat.TurnScheduler
import units.{BlackMage, Enemy, Knight}
import actions.{Attack, Move}

import actions.spells.Meteorite
import items.weapons.Wand
import map.Panel
import player.Player
import scala.util.Random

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

    gameController.registerPlayers(
      new Player(List(attacker)),
      new Player(List(target))
    )
    val result = gameController.executeAction(attack, target)

    assert(result)
    assertEquals(target.hp, 90)
    assertEquals(turnScheduler.actionBar(attacker), Some(0.0))
    assertEquals(gameController.currentUnit, None)
    assertEquals(gameController.lastMessage, "Action executed successfully.")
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

    gameController.registerPlayers(
      new Player(List(knight)),
      new Player(List(enemy))
    )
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
      weight = 20,
      attack = 10
    )

    val attack = new Attack("Attack")
    attacker.addAction(attack)
    turnScheduler.addUnit(attacker)
    turnScheduler.addUnit(target)
    turnScheduler.increaseActionBars(10.0)
    gameController.selectNextUnit()

    val player1 = new Player(List(attacker))
    val player2 = new Player(List(target))

    gameController.registerPlayers(player1, player2)

    val panel = new Panel(0, 0)
    panel.addUnit(target)
    target.setCurrentPanel(Some(panel))

    val result = gameController.executeAction(attack, target)
    assert(result)
    assertEquals(target.hp, 0)
    assert(!turnScheduler.units.contains(target))
    assert(gameController.isGameOver)
    assertEquals(gameController.lastMessage, "Game over!")

    gameController.selectNextUnit()
    assertEquals(gameController.currentUnit, None)
    assert(!panel.units.contains(target))
    assertEquals(target.currentPanel, None)
  }

  test("Units defeated by a meteorite are removed from combat") {
    val blackMage: BlackMage = new BlackMage(
      "Black Mage",
      maxHp = 60,
      defense = 10,
      weight = 5,
      maxMana = 100
    )

    val enemy: Enemy = new Enemy(
      "Enemy",
      maxHp = 20,
      defense = 10,
      weight = 20,
      attack = 10
    )

    val wand = new Wand(
      "Wand",
      damage = 5,
      weight = 2,
      owner = None,
      magicDamage = 20
    )

    val panel = new Panel(0,0)
    panel.addUnit(enemy)
    enemy.setCurrentPanel(Some(panel))
    val meteorite = new Meteorite("Meteorite")
    blackMage.equipWeapon(wand)
    blackMage.addAction(meteorite)

    turnScheduler.addUnit(blackMage)
    turnScheduler.addUnit(enemy)

    gameController.selectNextUnit()
    val result = gameController.executeAction(meteorite, panel)

    assert(result)
    assertEquals(enemy.hp, 0)
    assert(!turnScheduler.units.contains(enemy))
    assert(!panel.units.contains(enemy))
    assertEquals(enemy.currentPanel, None)
  }

  test("The controller cannot select a unit when the scheduler is empty") {
    gameController.selectNextUnit()
    assertEquals(gameController.currentUnit, None)
  }

  test("A game starts without being over") {
    assert(!gameController.isGameOver)
  }

  test("The controller is notified when a player is defeated") {
    val enemy1 = new Enemy(
      "Enemy1",
      maxHp = 100,
      defense = 10,
      weight = 10,
      attack = 20
    )

    val enemy2 = new Enemy(
      "Enemy2",
      maxHp = 100,
      defense = 10,
      weight = 10,
      attack = 20
    )

    val player1 = new Player(List(enemy1))
    val player2 = new Player(List(enemy2))

    gameController.registerPlayers(player1, player2)

    enemy1.receiveDamage(100)

    assert(gameController.isGameOver)
    assert(!player2.isDefeated)
  }

  test("The game continues while both players have living units") {
    val enemy1 = new Enemy(
      "Enemy1",
      maxHp = 100,
      defense = 10,
      weight = 10,
      attack = 20
    )

    val enemy2 = new Enemy(
      "Enemy2",
      maxHp = 100,
      defense = 10,
      weight = 10,
      attack = 20
    )

    val enemy3 = new Enemy(
      "Enemy3",
      maxHp = 100,
      defense = 10,
      weight = 10,
      attack = 20
    )

    val player1 = new Player(List(enemy1, enemy2))
    val player2 = new Player(List(enemy3))

    gameController.registerPlayers(player1, player2)

    enemy1.receiveDamage(100)

    assert(!gameController.isGameOver)

    enemy3.receiveDamage(100)

    assert(gameController.isGameOver)
  }

  test("Actions cannot be executed after the game is over") {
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
      attack = 20
    )

    val player1 = new Player(List(attacker))
    val player2 = new Player(List(target))

    gameController.registerPlayers(player1, player2)
    turnScheduler.addUnit(attacker)
    gameController.selectNextUnit()
    assertEquals(gameController.currentUnit, Some(attacker))
    val origin = new Panel(0, 0)
    val destination = new Panel(0, 1)

    origin.addNeighbor(destination)
    origin.addUnit(attacker)
    attacker.setCurrentPanel(Some(origin))

    val move = new Move("Move")
    attacker.addAction(move)

    target.receiveDamage(100)
    assert(gameController.isGameOver)

    val result = gameController.executeAction(move, destination)

    assert(!result)
    assertEquals(attacker.currentPanel, Some(origin))
  }

  test("Resetting action bars does not reopen a finished game") {
    val enemy1 = new Enemy(
      "Enemy1",
      maxHp = 100,
      defense = 10,
      weight = 10,
      attack = 20
    )

    val enemy2 = new Enemy(
      "Enemy2",
      maxHp = 100,
      defense = 10,
      weight = 10,
      attack = 20
    )

    val player1 = new Player(List(enemy1))
    val player2 = new Player(List(enemy2))
    gameController.registerPlayers(player1, player2)
    turnScheduler.addUnit(enemy1)
    gameController.selectNextUnit()
    enemy2.receiveDamage(100)
    assert(gameController.isGameOver)
    gameController.reset()
    assert(gameController.isGameOver)
    assertEquals(gameController.currentUnit, None)
    assertEquals(turnScheduler.actionBar(enemy1), Some(0.0))

  }

  test("The controller stops observing previously registered players") {
    val enemy1 = new Enemy(
      "Enemy1", maxHp = 100,
      defense = 10, weight = 10, attack = 20
    )

    val enemy2 = new Enemy(
      "Enemy2", maxHp = 100,
      defense = 10, weight = 10, attack = 20
    )

    val enemy3 = new Enemy(
      "Enemy3", maxHp = 100,
      defense = 10, weight = 10, attack = 20
    )

    val enemy4 = new Enemy(
      "Enemy4", maxHp = 100,
      defense = 10, weight = 10, attack = 20
    )

    gameController.registerPlayers(
      new Player(List(enemy1)),
      new Player(List(enemy2))
    )
    gameController.registerPlayers(
      new Player(List(enemy3)),
      new Player(List(enemy4))
    )
    enemy1.receiveDamage(100)
    assert(!gameController.isGameOver)
    enemy3.receiveDamage(100)
    assert(gameController.isGameOver)
  }

  test("The controller initializes two players with random characters") {
    gameController.initializeGame(3, new Random(42))

    assertEquals(gameController.players.size, 2)
    assertEquals(gameController.players.head.unitList.size, 3)
    assertEquals(gameController.players(1).unitList.size, 3)
    assert(!gameController.isGameOver)
  }

  test("All generated units are registered in the scheduler") {
    gameController.initializeGame(3, new Random(42))
    val units = gameController.players.flatMap(_.unitList)

    assertEquals(turnScheduler.units.size, 6)
    assertEquals(turnScheduler.units.toSet, units.toSet)

    units.foreach(unit =>
      assertEquals(turnScheduler.actionBar(unit), Some(0.0))
    )
  }

  test("The generated units have initial actions") {
    gameController.initializeGame(3, new Random(42))
    val units = turnScheduler.units
    units.foreach(unit => {
      assert(unit.findAction("Attack").isDefined)
      assert(unit.findAction("Move").isDefined)
      assertEquals(unit.hp, unit.maxHp)
    })
  }

  test("The controller can select a unit after initializing the game") {
    gameController.initializeGame(3, new Random(42))
    gameController.selectNextUnit()
    assert(gameController.currentUnit.isDefined)
    assert(turnScheduler.units.contains(
      gameController.currentUnit.get
    ))
  }

  test("The controller cannot initialize a game with empty players") {
    intercept[IllegalArgumentException] {
      gameController.initializeGame(0, new Random(42))
    }
  }

  test("The controller cannot initialize a game with negative units") {
    intercept[IllegalArgumentException] {
      gameController.initializeGame(-1, new Random(42))
    }
  }

  test("Initializing a new game removes previous units") {
    gameController.initializeGame(3, new Random(42))

    val previousUnits = turnScheduler.units

    gameController.initializeGame(2, new Random(10))

    assertEquals(turnScheduler.units.size, 4)

    previousUnits.foreach(unit =>
      assert(!turnScheduler.units.contains(unit))
    )
  }

  test("The controller can initialize a new game after game over") {
    gameController.initializeGame(3, new Random(42))
    val player = gameController.players.head
    player.unitList.foreach(unit =>
      unit.receiveAttack(unit.hp + unit.defense)
    )
    assert(gameController.isGameOver)
    gameController.initializeGame(3, new Random(10))
    assert(!gameController.isGameOver)
    assertEquals(gameController.currentUnit, None)
    assertEquals(gameController.lastMessage, "")
    assertEquals(turnScheduler.units.size, 6)
  }

  test("Previous players cannot finish a newly initialized game") {
    gameController.initializeGame(3, new Random(42))
    val previousPlayer = gameController.players.head
    gameController.initializeGame(3, new Random(10))
    previousPlayer.unitList.foreach(unit =>
      unit.receiveAttack(unit.hp + unit.defense)
    )
    assert(!gameController.isGameOver)
  }

  test("All generated units have an initial panel") {
    gameController.initializeGame(3, new Random(42))
    turnScheduler.units.foreach(unit =>
      assert(unit.currentPanel.isDefined)
    )
  }

  test("Generated units are registered in their initial panels") {
    gameController.initializeGame(3, new Random(42))
    turnScheduler.units.foreach(unit => {
      val panel = unit.currentPanel.get
      assert(panel.units.contains(unit))
    })
  }

  test("A generated unit can move to an adjacent panel") {
    gameController.initializeGame(3, new Random(42))
    gameController.selectNextUnit()
    val unit = gameController.currentUnit.get
    val origin = unit.currentPanel.get
    val destination = origin.neighbors.head
    val move = unit.findAction("Move").get

    assert(gameController.executeAction(move, destination))
    assertEquals(unit.currentPanel, Some(destination))
    assert(!origin.units.contains(unit))
    assert(destination.units.contains(unit))
  }

  test("A unit cannot attack a teammate") {
    val attacker = new Enemy("Attacker", 100, 10, 5, 30)
    val teammate = new Enemy("Teammate", 100, 10, 10, 20)
    val opponent = new Enemy("Opponent", 100, 10, 10, 20)

    gameController.registerPlayers(
      new Player(List(attacker, teammate)),
      new Player(List(opponent))
    )

    val attack = new Attack("Attack")
    attacker.addAction(attack)

    turnScheduler.addUnit(attacker)
    turnScheduler.addUnit(teammate)
    turnScheduler.addUnit(opponent)

    gameController.selectNextUnit()

    assert(!gameController.executeAction(attack, teammate))
    assertEquals(teammate.hp, 100)
    assertEquals(gameController.currentUnit, Some(attacker))
    assertEquals(turnScheduler.actionBar(attacker), Some(5.0))
  }

  test("A unit cannot attack itself") {
    val attacker = new Enemy("Attacker", 100, 10, 5, 30)
    val opponent = new Enemy("Opponent", 100, 10, 10, 20)

    gameController.registerPlayers(
      new Player(List(attacker)),
      new Player(List(opponent))
    )

    val attack = new Attack("Attack")
    attacker.addAction(attack)

    turnScheduler.addUnit(attacker)
    turnScheduler.addUnit(opponent)

    gameController.selectNextUnit()

    assert(!gameController.executeAction(attack, attacker))
    assertEquals(attacker.hp, 100)
    assertEquals(gameController.currentUnit, Some(attacker))
  }

  test("A unit can attack an opponent") {
    val attacker = new Enemy("Attacker", 100, 10, 5, 30)
    val opponent = new Enemy("Opponent", 100, 10, 10, 20)

    gameController.registerPlayers(
      new Player(List(attacker)),
      new Player(List(opponent))
    )

    val attack = new Attack("Attack")
    attacker.addAction(attack)

    turnScheduler.addUnit(attacker)
    turnScheduler.addUnit(opponent)

    gameController.selectNextUnit()

    assert(gameController.executeAction(attack, opponent))
    assertEquals(opponent.hp, 80)
    assertEquals(gameController.currentUnit, None)
  }
}
