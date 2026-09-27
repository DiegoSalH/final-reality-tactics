package cl.uchile.dcc
package items.weapons

import units.Character

/**
 * Base class for all magical weapons in the game
 *
 * A magical weapon has all properties of a regular weapon and
 * additionally provides magical damage
 *
 * @param name the name of the weapon
 * @param damage the damage points of the weapon
 * @param weight the weight of the weapon
 * @param owner the character that owns the weapon, if it has one
 * @param magicDamage the magical damage points of the weapon
 */
abstract class AbstractMagicWeapon(name: String,
                                   damage: Int,
                                   weight: Int,
                                   owner: Option[Character],
                                   val magicDamage: Int) extends AbstractWeapon(name, damage, weight, owner) with MagicWeapon

