package cl.uchile.dcc
package items.weapons

import units.Character

import actions.Source

/**
 * Represents a dagger weapon in the game
 *
 * @param name the name of the dagger
 * @param damage the damage points of the dagger
 * @param weight the weight of the dagger
 * @param owner the character that owns the dagger, if it has one
 */
class Dagger(name: String, damage: Int, weight: Int, owner:Option[Character]) extends AbstractWeapon(name, damage, weight, owner) {

  /**
   * Delegates the dagger equip operation to the source through double dispatch.
   *
   * @param source the entity attempting to equip the dagger
   * @return true if the dagger is equipped successfully, false otherwise
   */
  override def receiveEquip(source: Source): Boolean = {
    source.equipDagger(this)
  }
}
