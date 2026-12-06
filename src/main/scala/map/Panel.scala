package cl.uchile.dcc
package map

import units.GameUnit
import actions.Target

import exceptions.InvalidMovementException

import scala.collection.mutable.ArrayBuffer

/**
 * Represents a panel in the game map
 *
 * A panel is identified by its coordinates and stores the units currently located in it
 * It also keeps track of the adjacent panels to which units may move
 *
 * @param x the x coordinate of the panel
 * @param y the y coordinate of the panel
 */
class Panel(val x: Int, val y: Int) extends Target{

  private val _units: ArrayBuffer[GameUnit] = ArrayBuffer[GameUnit]()

  private val _neighbors: ArrayBuffer[Panel] = ArrayBuffer[Panel]()

  /** Returns an immutable list of the units currently located on this panel */
  def units: List[GameUnit] = _units.toList

  /** Returns an immutable list of the panels adjacent to this panel */
  def neighbors : List[Panel] = _neighbors.toList

  /**
   * Adds a unit to this panel
   *
   * @param unit the unit to add
   */
  def addUnit(unit: GameUnit): Unit = {
    _units += unit
  }

  /**
   * Removes a unit from this panel.
   *
   * @param unit the unit to remove
   */
  def removeUnit(unit: GameUnit): Unit = {
    _units -= unit
  }

  /**
   * Determines whether another panel is orthogonally adjacent
   * to this panel.
   *
   * @param other the panel to check
   * @return true if the panels are adjacent, false otherwise
   */
  private def isAdjacent(other: Panel): Boolean = {
    val xDistance = math.abs(x - other.x)
    val yDistance = math.abs(y - other.y)
    xDistance+ yDistance == 1
  }

  /**
   * Adds an adjacent panel as a neighbor of this panel
   *
   * The neighbor relationship is bidirectional, so this panel is also registered as a neighbor
   * of the given panel
   *
   * @param other the panel to connect to this panel
   */
  def addNeighbor(other: Panel): Unit = {
    if (isAdjacent(other)) {
      if (!_neighbors.contains(other)) {
        _neighbors += other
      }
      if (!other._neighbors.contains(this)) {
        other._neighbors += this
      }
    }
  }

  /**
   * Attempts to move a unit from its current panel to this panel.
   *
   * Updates both panels and the unit's current panel reference
   * when the movement succeeds.
   *
   * @param source the unit attempting to move
   * @return true if the movement succeeds, false if the unit has no current panel
   * @throws InvalidMovementException if this panel is not adjacent to the origin
   */
  override def receiveMove(source: GameUnit): Boolean = {
    if (source.currentPanel.isEmpty) {
      false
    } else {
      val origin = source.currentPanel.get
      if (!origin.neighbors.contains(this)) {
        throw new InvalidMovementException("Unit can only move to an adjacent panel")
      } else {
        origin.removeUnit(source)
        addUnit(source)
        source.setCurrentPanel(Some(this))
        true
      }
    }
  }

  /**
   * Applies meteorite damage to all living units located on this panel.
   *
   * @param damage the magical damage applied to each living unit
   * @return true after applying the spell's effect
   */
  override def receiveMeteorite(damage: Int): Boolean = {
    units.filter(_.hp > 0).foreach(_.receiveMeteorite(damage))
    true
  }

  /**
   * Returns all defeated units currently located on this panel.
   *
   * @return the list of units whose health points have reached zero
   */
  override def defeatedUnits: List[GameUnit] = {
    units.flatMap(_.defeatedUnit) //flatMap le quita los Some y los None
  }
}