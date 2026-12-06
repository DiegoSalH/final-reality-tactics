package cl.uchile.dcc
package factory

import items.weapons.{Wand, Weapon}
import units.Character
import scala.util.Random

/**
 * Factory responsible for creating wands with random physical damage,
 * magical damage and weight.
 *
 * @param random the random number generator
 */
class WandFactory(random: Random) extends WeaponFactory {

  /**
   * Creates a wand with randomly generated attributes.
   *
   * @param owner the optional owner of the wand
   * @return the newly created wand
   */
  override def createWeapon(owner: Option[Character]): Weapon = {
    val damage = 5 + random.nextInt(11)
    val weight = 3 + random.nextInt(6)
    val magicDamage = 20 + random.nextInt(21)
    new Wand("Wand", damage, weight, owner, magicDamage)
  }
}
