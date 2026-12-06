package cl.uchile.dcc
package player

import scala.collection.mutable.ArrayBuffer
import units.GameUnit
import observer.{Observer, Subject, BaseSubject}

/**
 * Represents a player participating in the game.
 *
 * A player controls a collection of game units and is considered
 * defeated when no units remain in that collection.
 *
 * Acts as an observer of its units and as a subject that notifies
 * its observers when the player is defeated.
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

  /**
   * Handles the defeat of a controlled unit.
   *
   * Removes the defeated unit from the player's collection and
   * detaches this player from the unit. If no units remain,
   * notifies the registered observers.
   *
   * @param subject the subject that sends the notification
   * @param event   the defeated unit
   */
  override def update(subject: Subject[GameUnit], event: GameUnit): Unit = {
    val wasDefeated = isDefeated
    _unitList -= event
    subject.detach(this)

    if (!wasDefeated && isDefeated) {
      notifyObservers(this)
    }
  }

}
