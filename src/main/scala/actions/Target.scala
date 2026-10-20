package cl.uchile.dcc
package actions

trait Target {
  def receiveAttack (source: Source, action: Action): Boolean = false
}
