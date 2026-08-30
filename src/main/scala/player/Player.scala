package cl.uchile.dcc
package player

import scala.collection.mutable.ArrayBuffer
import units.GameUnit

class Player(val unitList: ArrayBuffer[GameUnit]) {
  def isDefeated: Boolean = unitList.isEmpty
}
