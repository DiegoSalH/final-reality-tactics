package cl.uchile.dcc
package controller

import combat.TurnScheduler
import units.GameUnit
import actions.{Action, Target}
import player.Player
import observer.{Observer, Subject}
import exceptions.ActionException
import factory.{
  CharacterFactory,
  KnightFactory,
  ArcherFactory,
  ThiefFactory,
  BlackMageFactory,
  WhiteMageFactory
}
import scala.util.Random
import map.Panel

/**
 * Coordinates combat turns and action execution.
 *
 * The controller selects the next unit according to the turn scheduler,
 * exposes its available actions and executes actions while handling
 * action-related failures.
 *
 * @param scheduler the scheduler responsible for managing unit action bars
 * @param actionBarStep the amount added to action bars on each scheduler update
 */
class GameController(val scheduler: TurnScheduler, val actionBarStep: Double = 1.0) extends Observer[Player] {

  private var _currentUnit: Option[GameUnit] = None
  private var _players: List[Player] = Nil
  private var _gameOver: Boolean = false
  private var _lastMessage: String = ""

  def players: List[Player] = _players

  def lastMessage: String = _lastMessage

  /** Returns whether the game has ended. */
  def isGameOver: Boolean = _gameOver

  /** Returns the unit whose turn is currently active, if any. */
  def currentUnit: Option[GameUnit] = _currentUnit


  /**
   * Selects the next unit whose action bar is complete.
   *
   * Action bars are increased until at least one unit is ready.
   */
  def selectNextUnit(): Unit = {
    if (isGameOver || scheduler.units.isEmpty) {
      _currentUnit = None
    } else {
      while (scheduler.nextUnit.isEmpty) {
        scheduler.increaseActionBars(actionBarStep)
      }
      _currentUnit = scheduler.nextUnit
    }
  }

  /** Returns the actions available to the given unit. */
  def availableActions(unit: GameUnit): List[Action] = {
    unit.actions
  }

  /** Returns the actions available to the current unit. */
  def availableCurrentUnitActions: List[Action] = {
    if (_currentUnit.isEmpty) {
      Nil
    } else {
      _currentUnit.get.actions
    }
  }

  /**
   * Executes an action using the current unit.
   *
   * A successful action ends the current turn and resets the unit action bar.
   * Action exceptions are caught and reported as unsuccessful executions.
   *
   * @param action the action to execute
   * @param target the target of the action
   * @return true if the action succeeds, false otherwise
   */
  def executeAction(action: Action, target: Target): Boolean = {
    if (isGameOver) {
      return false
    }
    if (_currentUnit.isEmpty) {
      false
    } else {
      val unit = _currentUnit.get

      try {
        val success = unit.doAction(action, target)

        if (success) {
          target.defeatedUnits.foreach(unit => {
            scheduler.removeUnit(unit)
            unit.currentPanel.foreach(panel => {
              panel.removeUnit(unit)
            })
            unit.setCurrentPanel(None)
          })
          scheduler.resetActionBar(unit)
          _currentUnit = None
          if (isGameOver) {
            _lastMessage = "Game over!"
          } else {
            _lastMessage = "Action executed successfully."
          }
          println(_lastMessage)
        }
        success
      } catch {
        case e: ActionException =>
          println(e.getMessage)
          false
      }
    }
  }

  /** Resets all action bars and clears the current unit. */
  def reset(): Unit = {
    scheduler.units.foreach(unit => scheduler.resetActionBar(unit))
    _currentUnit = None
  }

  def registerPlayers(player1: Player, player2: Player): Unit = {
    _players.foreach(player => player.detach(this))
    _players = List(player1, player2)
    _players.foreach(player => player.attach(this))
  }

  override def update(subject: Subject[Player], event: Player): Unit = {
    _gameOver = true
  }

  private def createPlayer(playerNumber: Int, unitsPerPlayer: Int, factories:List[CharacterFactory], random:Random): Player = {
    val units = (for (i <- 1 to unitsPerPlayer) yield {
      val factory = factories(random.nextInt(factories.size))
      factory.createCharacter(s"Player $playerNumber - Character $i")
    }).toList
    new Player(units)
  }

  private def initializePanels(player1: Player, player2: Player): Unit = {
    val panel1 = new Panel(0, 0)
    val panel2 = new Panel(1, 0)
    panel1.addNeighbor(panel2)
    player1.unitList.foreach(unit => {
      panel1.addUnit(unit)
      unit.setCurrentPanel(Some(panel1))
    })
    player2.unitList.foreach(unit => {
      panel2.addUnit(unit)
      unit.setCurrentPanel(Some(panel2))
    })
  }

  def initializeGame(unitsPerPlayer: Int, random: Random = new Random()): Unit = {
    require(unitsPerPlayer > 0) //para lanzar una excepcion en el caso de que no sea mayor a 0
    val factories: List[CharacterFactory] = List(
      new KnightFactory(random),
      new ArcherFactory(random),
      new ThiefFactory(random),
      new BlackMageFactory(random),
      new WhiteMageFactory(random)
    )
    val player1 = createPlayer(1, unitsPerPlayer, factories, random)
    val player2 = createPlayer(2, unitsPerPlayer, factories, random)
    scheduler.units.foreach(unit => scheduler.removeUnit(unit))
    _currentUnit = None
    _gameOver = false
    _lastMessage = ""
    registerPlayers(player1, player2)
    initializePanels(player1, player2)
    _players.foreach(player => player.unitList.foreach(unit => scheduler.addUnit(unit)))
  }
}
