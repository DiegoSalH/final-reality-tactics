package cl.uchile.dcc
package observer

/**
 * Represents an observer that receives notifications from a subject.
 *
 * @tparam T the type of event received by the observer
 */
trait Observer[T] {

  /**
   * Updates the observer when an event occurs in a subject.
   *
   * @param subject the subject that sends the notification
   * @param event   the event associated with the notification
   */
  def update(subject: Subject[T], event: T): Unit
}
