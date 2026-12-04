package cl.uchile.dcc
package observer

trait Subject[T] {

  def attach(observer: Observer[T]): Unit

  def detach(observer: Observer[T]): Unit

  protected def notifyObservers(event: T): Unit

}
