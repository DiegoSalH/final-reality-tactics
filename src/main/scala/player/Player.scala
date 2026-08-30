package cl.uchile.dcc
package player

import scala.collection.mutable.ArrayBuffer
import units.Unit

class Player(val unitList: ArrayBuffer[Unit]) {
  def isDefeated: Boolean = unitList.isEmpty
}
