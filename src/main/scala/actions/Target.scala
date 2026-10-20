package cl.uchile.dcc
package actions

trait Target {
  def receiveAttack (source: Source, action: Attack): Boolean = false
}
