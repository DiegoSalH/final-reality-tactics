package cl.uchile.dcc
package observer

import scala.collection.mutable

class BaseSubject[T] extends Subject[T] {
  private val observers =
    mutable.LinkedHashSet.empty[Observer[T]]

  override def attach(observer: Observer[T]): Unit = {
    observers.add(observer)
  }

  override def detach(observer: Observer[T]): Unit = {
    observers.remove(observer)
  }

  override protected def notifyObservers(event: T): Unit = {
    observers.toList.foreach(observer =>
      observer.update(this, event)
    )
  }
}
