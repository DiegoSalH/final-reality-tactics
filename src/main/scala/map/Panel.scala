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

}