package cl.uchile.dcc
package items.weapons

import units.Character
import items.AbstractItem

/**
 * Base class for all weapons in the game
 *
 * It provides the common damage, weight and ownership properties
 * shared by every weapon
 *
 * @param name the name of the weapon
 * @param damage the damage points of the weapon
 * @param weight the weight of the weapon
 * @param owner the character that owns the weapon, if it has one
 */
abstract class AbstractWeapon(name: String,
                              val damage: Int,
                              val weight: Int,
                              val owner: Option[Character]) extends AbstractItem(name) with Weapon
//si necesito de repente cambiar el dueño de un arma, deberia crear un metodo, pero mientras lo deje como val solamente.