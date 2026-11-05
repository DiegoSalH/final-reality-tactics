package cl.uchile.dcc
package actions
import units.GameUnit
import exceptions.InvalidTargetException

/**
 * Represents an entity that can receive actions.
 *
 * Concrete targets override the operations they are able to receive.
 * Unsupported operations return false or throw an exception when the
 * target violates a game restriction.
 */
trait Target {

  /** Receives a physical attack with the given damage. */
  def receiveAttack (damage: Int): Boolean = false

  /** Receives a movement request from the given unit. */
  def receiveMove(source: GameUnit): Boolean = false

  /** Receives a weapon equip request from the given source. */
  def receiveEquip(source: Source): Boolean = false

  /** Receives a potion consumption request from the given source. */
  def receiveConsume(source: Source): Boolean = false

  /** Receives damage from the Thunder spell. */
  def receiveThunder(damage: Int): Boolean = false

  /** Receives damage from the Meteorite spell. */
  def receiveMeteorite(damage: Int): Boolean = false

  /**
   * Receives a Heal spell.
   *
   * @throws InvalidTargetException if this target is not a character
   */
  def receiveHeal(magicDamage: Int): Boolean = {
    throw new InvalidTargetException("Heal can only target characters")
  }


  /**
   * Receives a Purify spell.
   *
   * @throws InvalidTargetException if this target is not an enemy
   */
  def receivePurify(magicDamage: Int): Boolean = {
    throw new InvalidTargetException("Purify can only target enemies")
  }

  /** Returns the defeated unit represented by this target, if there is one. */
  def defeatedUnit: Option[GameUnit] = None

  /**
   * Returns all defeated units represented by this target.
   *
   * This allows targets such as panels to represent multiple defeated units.
   */
  def defeatedUnits: List[GameUnit] = defeatedUnit.toList
}
