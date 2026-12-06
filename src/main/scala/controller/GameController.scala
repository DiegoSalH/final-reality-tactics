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
 * Coordinates game initialization, combat turns and action execution.
 *
 * Acts as a client of CharacterFactory to generate players and
 * their initial resources.
 *
 * Uses the turn scheduler to determine the order of combat and
 * observes the players to detect when the game has ended.
 *
 * @param scheduler the scheduler responsible for managing unit action bars
 * @param actionBarStep the amount added to action bars on each scheduler update
 */
class GameController(val scheduler: TurnScheduler, val actionBarStep: Double = 1.0) extends Observer[Player] {

  private var _currentUnit: Option[GameUnit] = None
  private var _players: List[Player] = Nil
  private var _gameOver: Boolean = false
  private var _lastMessage: String = ""

  /** Returns the players registered in the current game. */
  def players: List[Player] = _players

  /** Returns the message stored after the most recent successful action. */
  def lastMessage: String = _lastMessage

  /** Returns whether the game has ended. */
  def isGameOver: Boolean = _gameOver

  /** Returns the unit whose turn is currently active, if any. */
  def currentUnit: Option[GameUnit] = _currentUnit


  /**
   * Selects the next unit whose action bar is complete.
   *
   * Action bars are increased until at least one unit is ready.
   * No unit is selected if the game has ended or the scheduler is empty.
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

  /**
   * Returns the actions available to the given unit.
   *
   * @param unit the unit whose actions are requested
   * @return the list of available actions
   */
  def availableActions(unit: GameUnit): List[Action] = {
    unit.actions
  }

  /**
   * Returns the actions available to the current unit.
   *
   * @return the available actions, or an empty list if no unit is selected
   */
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
   * A successful action ends the current turn and resets the unit's
   * action bar. Defeated units are removed from the scheduler and
   * their corresponding panels.
   *
   * Reports successful actions and game termination through messages.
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
      if (action.requiresEnemyTarget && !isEnemyTarget(unit, target)) {
        return false
      }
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

  /**
   * Resets all action bars and clears the current unit.
   *
   * Does not initialize a new game or change its game-over state.
   */
  def reset(): Unit = {
    scheduler.units.foreach(unit => scheduler.resetActionBar(unit))
    _currentUnit = None
  }

  /**
   * Determines whether the source and target belong to opposing players.
   *
   * @param source the unit performing the action
   * @param target the selected target
   * @return true if both entities belong to different registered players
   */
  private def isEnemyTarget(source: GameUnit, target: Target): Boolean = {
    val sourcePlayer = _players.find(_.unitList.contains(source))
    val targetPlayer = _players.find(player =>
      player.unitList.exists(unit => unit eq target)
    )
    sourcePlayer.isDefined && targetPlayer.isDefined && sourcePlayer != targetPlayer
  }

  /**
   * Registers two players and observes their defeat notifications.
   *
   * Detaches the controller from previously registered players
   * before registering the new ones.
   *
   * @param player1 the first player
   * @param player2 the second player
   */
  def registerPlayers(player1: Player, player2: Player): Unit = {
    _players.foreach(player => player.detach(this))
    _players = List(player1, player2)
    _players.foreach(player => player.attach(this))
  }

  /**
   * Handles a player defeat notification and marks the game as over.
   *
   * @param subject the subject that sends the notification
   * @param event   the defeated player
   */
  override def update(subject: Subject[Player], event: Player): Unit = {
    _gameOver = true
  }

  /**
   * Creates a player with randomly generated characters.
   *
   * @param playerNumber   the number used to identify the player
   * @param unitsPerPlayer the number of characters to generate
   * @param factories      the available character factories
   * @param random         the random number generator
   * @return the newly created player
   */
  private def createPlayer(playerNumber: Int, unitsPerPlayer: Int, factories:List[CharacterFactory], random:Random): Player = {
    val units = (for (i <- 1 to unitsPerPlayer) yield {
      val factory = factories(random.nextInt(factories.size))
      factory.createCharacter(s"Player $playerNumber - Character $i")
    }).toList
    new Player(units)
  }

  /**
   * Creates two adjacent panels and places each player's units
   * in their corresponding initial panel.
   *
   * @param player1 the first player
   * @param player2 the second player
   */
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

  /**
   * Initializes a new game with two randomly generated groups of characters.
   *
   * Uses character factories to create units with their initial attributes,
   * weapons, potions and available actions.
   *
   * Removes previous units from the scheduler, resets the game state,
   * registers the new players and places their units on adjacent panels.
   *
   * @param unitsPerPlayer the number of characters assigned to each player
   * @param random         the random number generator
   * @throws IllegalArgumentException if unitsPerPlayer is not positive
   */
  def initializeGame(unitsPerPlayer: Int, random: Random = new Random()): Unit = {
    require(unitsPerPlayer > 0)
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
