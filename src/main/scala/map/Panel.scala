package cl.uchile.dcc
package map

import units.GameUnit
import scala.collection.mutable.ArrayBuffer

class Panel(val x: Int, val y: Int) {
  val units: ArrayBuffer[GameUnit] = ArrayBuffer[GameUnit]()
  val neighbors: ArrayBuffer[Panel] = ArrayBuffer[Panel]()

  def addUnit(unit: GameUnit): Unit = {
    units += unit
  }
}