package cl.uchile.dcc
package items.weapons

import units.Character

import actions.Source

/**
 * Represents a bow weapon in the game
 *
 * @param name the name of the bow
 * @param damage the damage points of the bow
 * @param weight the weight of the bow
 * @param owner the character that owns the bow, if it has one
 */
class Bow(name: String, damage: Int, weight: Int, owner:Option[Character]) extends AbstractWeapon(name, damage, weight, owner) {

  override def receiveEquip(source: Source): Boolean = {
    source.equipBow(this)
  }
}