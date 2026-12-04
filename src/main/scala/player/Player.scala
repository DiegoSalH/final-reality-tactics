package cl.uchile.dcc
package player

import scala.collection.mutable.ArrayBuffer
import units.GameUnit
import observer.{Observer, Subject, BaseSubject}

/**
 * Represents a player participating in the game
 *
 * A player controls a collection of game units and is considered defeated when no
 * units remain in that collection
 *
 * @param initialUnits the units initially controlled by the player
 */
class Player(initialUnits: List[GameUnit] = List.empty) extends Observer[GameUnit] with BaseSubject[Player]{

  private val _unitList: ArrayBuffer[GameUnit] = ArrayBuffer.from(initialUnits)

  _unitList.foreach(unit => unit.attach(this))

  /** Returns an immutable list of the units controlled by the player */
  def unitList: List[GameUnit] = _unitList.toList

  /** Returns whether this player has no remaining units  */
  def isDefeated: Boolean = _unitList.isEmpty

  override def update(subject: Subject[GameUnit], event: GameUnit): Unit = {
    val wasDefeated = isDefeated
    _unitList -= event
    subject.detach(this)

    if (!wasDefeated && isDefeated) {
      notifyObservers(this)
    }
  }

}
