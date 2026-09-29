package cl.uchile.dcc
package combat

import units.GameUnit

import scala.collection.mutable.Map

/**
 * Manages the action bars of the units participating in battle
 */
class TurnScheduler {

  private val _actionBars: Map[GameUnit, Double] = Map[GameUnit, Double]()

  /**
   * Returns the maximum action bar value of the given unit, if its in the scheduler
   *
   * @param unit the unit whose maximum action bar value is requested
   * @return the maximum action bar value, or None if the unit its not in the scheduler
   */
  def actionBarMax(unit: GameUnit): Option[Double] = {
    _actionBars.get(unit).map(_=> unit.actionBarMax)
  }

  /** Returns an immutable list of the units currently in the scheduler */
  def units: List[GameUnit] = _actionBars.keys.toList

  /**
   * Adds a unit to this scheduler with an initial action bar value of 0.0
   *
   * If the unit is already in, no changes are made
   *
   * @param unit the unit to add
   */
  def addUnit(unit: GameUnit): Unit = {
    if (!_actionBars.contains(unit)) {
      _actionBars(unit) = 0.0
    }
  }

  /**
   * Removes a unit from this scheduler
   *
   * If the unit is not in, no changes are made
   *
   * @param unit the unit to remove
   */
  def removeUnit(unit: GameUnit): Unit = {
    _actionBars.remove(unit)
  }

  /**
   * Returns the current action bar value of the given unit, if its in the scheduler
   *
   * @param unit the unit whose action bar is required
   * @return the current action bar value, or None
   */
  def actionBar(unit: GameUnit): Option[Double] = {
    _actionBars.get(unit)
  }

  /**
   * Resets the action bar of the given unit, if the unit its in the scheduler
   *
   * @param unit the unit whose action bar will be reset
   */
  def resetActionBar(unit: GameUnit): Unit = {
    if (_actionBars.contains(unit)) {
      _actionBars(unit) = 0.0
    }
  }

  /**
   * Increase the action bar of every unit in the scheduler by the given amount
   *
   * Negative amounts are not considered
   *
   * @param amount the amount to add to each action bar
   */
  def increaseActionBars(amount: Double): Unit = {
    if (amount >= 0) {
      _actionBars.keys.foreach( unit =>
        _actionBars(unit) += amount
      )
    }
  }

  /**
   * Returns whether the given unit has completed its action bar
   *
   * A unit has completed its action bar when its current action bar value is
   * greater than or equal to its maximum action bar value
   *
   * @param unit the unit to check
   * @return Some(true) if the unit completed its action bar, Some(false) if it has not, or None if the unit isn't in the scheduler
   */
  def completedActionBar(unit: GameUnit): Option[Boolean] = {
    _actionBars.get(unit).map(_ >= unit.actionBarMax)
  }

  /**
   * Returns all units that have completed their action bars
   *
   * The units are ordered from highest to lowest according to the amount they exceed their maximum action bar value
   *
   * @return the completed units ordered by their action bar excess
   */
  def completedUnits: List[GameUnit] = {
    val completed = units.filter(unit => completedActionBar(unit).contains(true))  //Aqui en algun punto quizas deberia decir que pasa con un "empate"
    completed.sortBy(unit => _actionBars(unit) - unit.actionBarMax).reverse
  }

  /**
   * Returns the unit whose turn should be next
   *
   * The selected unit is the completed unit with the highest action bar excess
   *
   * @return the next unit to act, or None if no unit has completed its action bar
   */
  def nextUnit: Option[GameUnit] = {
    completedUnits.headOption
  }

}
