package cl.uchile.dcc
package observer

trait Observer[T] {


  def update(subject: Subject[T], event: T): Unit
}
