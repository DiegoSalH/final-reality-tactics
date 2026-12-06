package cl.uchile.dcc
package items.weapons

import units.Character

import actions.Source

/**
 * Represents a magical wand weapon in the game
 *
 * In addition to damage, a wand provides magical damage
 *
 * @param name the name of the wand
 * @param damage the damage points of the wand
 * @param weight the weight of the wand
 * @param owner the character that owns the wand, if it has one
 * @param magicDamage the magical damage points of the wand
 */
class Wand(name: String, damage: Int, weight: Int, owner:Option[Character], magicDamage: Int) extends AbstractMagicWeapon(name, damage, weight, owner, magicDamage) {

  /**
   * Delegates the wand equip operation to the source through double dispatch.
   *
   * @param source the entity attempting to equip the wand
   * @return true if the wand is equipped successfully, false otherwise
   */
  override def receiveEquip(source: Source): Boolean = {
    source.equipWand(this)
  }
}
