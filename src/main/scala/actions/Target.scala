package cl.uchile.dcc
package actions
import units.GameUnit

trait Target {
  def receiveAttack (damage: Int): Boolean = false
  def receiveMove(source: GameUnit): Boolean = false
  def receiveEquip(source: Source): Boolean = false
  def receiveConsume(source: Source): Boolean = false
  def receiveThunder(damage: Int): Boolean = false
  def receiveMeteorite(damage: Int): Boolean = false
  def receiveHeal(magicDamage: Int): Boolean = false
  def receivePurify(magicDamage: Int): Boolean = false
}
