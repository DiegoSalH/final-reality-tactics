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

  def removeUnit(unit: GameUnit): Unit = {
    _units -= unit
  }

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

  override def receiveMeteorite(damage: Int): Boolean = {
    units.filter(_.hp > 0).foreach(_.receiveMeteorite(damage))
    true
  }

  override def defeatedUnits: List[GameUnit] = {
    units.flatMap(_.defeatedUnit) //flatMap le quita los Some y los None
  }
}