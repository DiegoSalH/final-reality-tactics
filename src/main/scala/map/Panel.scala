package cl.uchile.dcc
package map

import units.GameUnit
import scala.collection.mutable.ArrayBuffer

class Panel(val x: Int, val y: Int) {

  private val _units: ArrayBuffer[GameUnit] = ArrayBuffer[GameUnit]()

  private val _neighbors: ArrayBuffer[Panel] = ArrayBuffer[Panel]()

  def units: List[GameUnit] = _units.toList

  def neighbors : List[Panel] = _neighbors.toList

  def addUnit(unit: GameUnit): Unit = {
    _units += unit
  }

  private def isAdjacent(other: Panel): Boolean = {
    val xDistance = math.abs(x - other.x)
    val yDistance = math.abs(y - other.y)
    xDistance+ yDistance == 1
  }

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
}