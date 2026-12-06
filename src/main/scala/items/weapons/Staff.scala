package cl.uchile.dcc
package items.weapons

import units.Character

import actions.Source

/**
 * Represents a magical staff weapon in the game
 *
 * In addition to damage, a staff provides magical damage
 *
 * @param name the name of the staff
 * @param damage the damage points of the staff
 * @param weight the weight of the staff
 * @param owner the character that owns the staff, if it has one
 * @param magicDamage the magical damage points of the staff
 */
class Staff(name: String, damage: Int, weight: Int, owner:Option[Character], magicDamage: Int) extends AbstractMagicWeapon(name, damage, weight, owner, magicDamage) {

  /**
   * Delegates the staff equip operation to the source through double dispatch.
   *
   * @param source the entity attempting to equip the staff
   * @return true if the staff is equipped successfully, false otherwise
   */
  override def receiveEquip(source: Source): Boolean = {
    source.equipStaff(this)
  }
}
