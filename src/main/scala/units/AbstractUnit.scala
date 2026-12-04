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

  def findAction(name: String): Option[Action] = {
    actions.find(action => action.name == name)
  }
  def actions: List[Action] = _actions

  /** Adds an action to the list of actions available to this unit. */
  def addAction(action: Action): Unit = {
    _actions = action :: _actions
  }

  def doAction(action: Action, target: Target): Boolean = {
    if (hp <= 0) {
        throw new DeadUnitException("A defeated unit cannot perform actions")
    } else if (actions.contains(action)) {
      action.execute(this, target)
    } else {
      false
    }
  }

  override def receiveAttack(damage: Int): Boolean = {
    validateCanReceiveAction()
    val finalDamage = math.max(0, damage - defense)
    receiveDamage(finalDamage)
    true
  }

  def hp: Int = _hp

  /**
   * Reduces the current health points of this unit
   *
   * Health points cannot fall below zero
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

  def defense: Int = _defense

  def actionBarMax: Double = weight.toDouble

  private var _currentPanel: Option[Panel] = None
  def currentPanel: Option[Panel] = _currentPanel

  def setCurrentPanel(panel: Option[Panel]): Unit = {
    _currentPanel = panel
  }

  override def move(target: Target): Boolean = {
    target.receiveMove(this)
  }

  override def receiveThunder(damage: Int): Boolean = {
    validateCanReceiveAction()
    receiveDamage(damage)
    true
  }

  override def receiveMeteorite(damage: Int): Boolean = {
    validateCanReceiveAction()
    receiveDamage(damage)
    true
  }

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
