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
 * @param unitList the units controlled by the player
 */
class Player(val unitList: ArrayBuffer[GameUnit]) {

  /** Returns whether this player has no remaining units  */
  def isDefeated: Boolean = unitList.isEmpty
}
