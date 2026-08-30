package cl.uchile.dcc
package player

import scala.collection.mutable.ArrayBuffer
import units.Character

class Player(val unitList: ArrayBuffer[Character]) {
  def isDefeated: Boolean = unitList.isEmpty
}
