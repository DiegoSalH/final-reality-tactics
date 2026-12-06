package cl.uchile.dcc
package units

import actions.{Action, Target}
import map.Panel

import exceptions.{DeadUnitException, DefeatedTargetException}
import observer.BaseSubject

/**
 * Base class for all units in the game
 *
 * It provides that common behavior shared by characters and enemies
 *
 * @param name the name of the unit
 * @param maxHp the maximum health points of the unit
 * @param _defense the initial defense points of the unit
 * @param weight the weight of the unit
 */
abstract class AbstractUnit(val name: String, val maxHp: Int, protected var _defense: Int, val weight: Int) extends GameUnit with BaseSubject[GameUnit]{
  private var _hp: Int = maxHp

  private var _actions: List[Action] = Nil

  /**
   * Searches for an available action by its name.
   *
   * @param name the name of the action to find
   * @return the matching action, or None if it is not available
   */
  def findAction(name: String): Option[Action] = {
    actions.find(action => action.name == name)
  }

  /** Returns the list of actions available to this unit. */
  def actions: List[Action] = _actions

  /**
   * Adds an action to the list of available actions.
   *
   * @param action the action to add
   */
  def addAction(action: Action): Unit = {
    _actions = action :: _actions
  }

  /**
   * Executes an available action on the given target.
   *
   * @param action the action to execute
   * @param target the target of the action
   * @return true if the action succeeds, false otherwise
   * @throws DeadUnitException if this unit is defeated
   */
  def doAction(action: Action, target: Target): Boolean = {
    if (hp <= 0) {
        throw new DeadUnitException("A defeated unit cannot perform actions")
    } else if (actions.contains(action)) {
      action.execute(this, target)
    } else {
      false
    }
  }

  /**
   * Receives a physical attack, reducing its damage according
   * to the defense of this unit.
   *
   * @param damage the incoming physical damage
   * @return true if the attack is received successfully
   * @throws DefeatedTargetException if this unit is defeated
   */
  override def receiveAttack(damage: Int): Boolean = {
    validateCanReceiveAction()
    val finalDamage = math.max(0, damage - defense)
    receiveDamage(finalDamage)
    true
  }

  /** Returns the current health points of this unit. */
  def hp: Int = _hp

  /**
   * Reduces the current health points of this unit.
   *
   * Health points cannot fall below zero. Registered observers
   * are notified when the unit transitions from alive to defeated.
   * Negative damage values are ignored.
   *
   * @param amount the amount of health points to remove
   */
  def receiveDamage(amount: Int): Unit = {
    val wasAlive = _hp > 0

    if (amount >= 0) {
      if (_hp - amount < 0) {
        _hp = 0
      } else {
        _hp -= amount
      }
    }

    if (wasAlive && _hp == 0) {
      notifyObservers(this)
    }
  }

  /**
   * Restores health points to this unit
   *
   * Health points cannot exceed the maximum health points of the unit
   *
   * @param amount the amount of health points to restore
   */
  def heal(amount: Int): Unit = {
    if (amount >= 0) {
      if (_hp + amount > maxHp) {
        _hp = maxHp
      } else {
        _hp += amount
      }
    }
  }

  /** Returns the current defense points of this unit. */
  def defense: Int = _defense

  /** Returns the action bar threshold based on the unit's weight. */
  def actionBarMax: Double = weight.toDouble

  private var _currentPanel: Option[Panel] = None

  /** Returns the panel currently occupied by this unit, if any. */
  def currentPanel: Option[Panel] = _currentPanel

  /**
   * Updates the reference to the panel occupied by this unit.
   *
   * @param panel the new panel, or None if the unit occupies no panel
   */
  def setCurrentPanel(panel: Option[Panel]): Unit = {
    _currentPanel = panel
  }

  /**
   * Attempts to move this unit to the given target.
   *
   * @param target the destination of the movement
   * @return true if the movement succeeds, false otherwise
   */
  override def move(target: Target): Boolean = {
    target.receiveMove(this)
  }

  /**
   * Receives magical damage from the Thunder spell.
   *
   * @param damage the magical damage to receive
   * @return true if the spell is received successfully
   * @throws DefeatedTargetException if this unit is defeated
   */
  override def receiveThunder(damage: Int): Boolean = {
    validateCanReceiveAction()
    receiveDamage(damage)
    true
  }

  /**
   * Receives magical damage from the Meteorite spell.
   *
   * @param damage the magical damage to receive
   * @return true if the spell is received successfully
   * @throws DefeatedTargetException if this unit is defeated
   */
  override def receiveMeteoriteDamage(damage: Int): Boolean = {
    validateCanReceiveAction()
    receiveDamage(damage)
    true
  }

  /**
   * Determines whether this unit has been defeated.
   *
   * @return this unit if its health points are zero, None otherwise
   */
  override def defeatedUnit: Option[GameUnit] = {
    if (hp == 0) {
      Some(this)
    } else {
      None
    }
  }

  /**
   * Ensures that this unit is able to receive an action.
   *
   * @throws DefeatedTargetException if the unit has no remaining health points
   */
  protected def validateCanReceiveAction(): Unit = {
    if (hp <= 0) {
      throw new DefeatedTargetException("A defeated unit cannot receive actions")
    }
  }
  
}
