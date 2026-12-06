package cl.uchile.dcc
package units

import actions.{Action, Source, Target}
import map.Panel
import observer.Subject


/**
 * Represents a unit that can participate in the game.
 *
 * A game unit can perform and receive actions, occupy a panel
 * and notify its observers when it is defeated.
 */
trait GameUnit extends Source with Target with Subject[GameUnit]{

  /** Returns the name of this unit */
  def name: String

  /** Returns the current health points of this unit */
  def hp: Int

  /** Returns the maximum health points of this unit. */
  def maxHp: Int

  /** Returns the current defense points of this unit */
  def defense: Int

  /** Returns the weight of this unit */
  def weight: Int

  /** Returns the maximum value of the action bar for this unit */
  def actionBarMax: Double

  /** Returns the panel currently occupied by this unit, if there is one. */
  def currentPanel: Option[Panel]

  /**
   * Updates the panel currently occupied by this unit.
   *
   * @param panel the new panel, or None if the unit is not currently on a panel
   */
  def setCurrentPanel(panel: Option[Panel]): Unit

  /**
   * Adds an action to the list of available actions.
   *
   * @param action the action to add
   */
  def addAction(action: Action): Unit

  /**
   * Receives damage from a meteorite affecting the unit's panel.
   *
   * @param damage the magical damage to receive
   * @return true if the damage is received successfully
   */
  def receiveMeteoriteDamage(damage: Int): Boolean
}
