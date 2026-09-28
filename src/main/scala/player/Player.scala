package cl.uchile.dcc
package player

import scala.collection.mutable.ArrayBuffer
import units.GameUnit

/**
 * Represents a player participating in the game
 *
 * A player controls a collection of game units and is considered defeated when no
 * units remain in that collection
 *
 * @param initialUnits the units initially controlled by the player
 */
class Player(initialUnits: List[GameUnit] = List.empty) {

  private val _unitList: ArrayBuffer[GameUnit] = ArrayBuffer.from(initialUnits)

  /** Returns an immutable list of the units controlled by the player */
  def unitList: List[GameUnit] = _unitList.toList

  /** Returns whether this player has no remaining units  */
  def isDefeated: Boolean = _unitList.isEmpty
}
