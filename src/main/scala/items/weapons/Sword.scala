package cl.uchile.dcc
package items.weapons

import units.Character

import actions.Source

/**
 * Represents a sword weapon in the game
 *
 * @param name the name of the sword
 * @param damage the damage points of the sword
 * @param weight the weight of the sword
 * @param owner the character that owns the sword, if it has one
 */
class Sword(name: String, damage: Int, weight: Int, owner:Option[Character]) extends AbstractWeapon(name, damage, weight, owner) {

  override def receiveEquip(source: Source): Boolean = {
    source.equipSword(this)
  }
}

