package cl.uchile.dcc
package actions

trait Source {
  def name: String
  def actions: List[Action]
  def findAction(name: String): Option[Action]
}
