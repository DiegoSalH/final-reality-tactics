package cl.uchile.dcc
package actions

trait Target {
  def receiveAttack (damage: Int): Boolean = false
}
