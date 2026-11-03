package cl.uchile.dcc
package actions
import units.GameUnit
import exceptions.InvalidTargetException

trait Target {
  def receiveAttack (damage: Int): Boolean = false
  def receiveMove(source: GameUnit): Boolean = false
  def receiveEquip(source: Source): Boolean = false
  def receiveConsume(source: Source): Boolean = false
  def receiveThunder(damage: Int): Boolean = false
  def receiveMeteorite(damage: Int): Boolean = false
  def receiveHeal(magicDamage: Int): Boolean = {
    throw new InvalidTargetException("Heal can only target characters")
  }

  def receivePurify(magicDamage: Int): Boolean = {
    throw new InvalidTargetException("Purify can only target enemies")
  }
  def defeatedUnit: Option[GameUnit] = None // es una forma generica para ver si algo esta derrotado, pero como target puede ser algo mas que unit es None
  def defeatedUnits: List[GameUnit] = defeatedUnit.toList  // soluciona lo de panel
}
