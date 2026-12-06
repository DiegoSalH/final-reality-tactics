package cl.uchile.dcc
package factory

import items.weapons.{Sword, Weapon}
import units.Character
import scala.util.Random

/**
 * Factory responsible for creating swords with random damage and weight.
 *
 * @param random the random number generator
 */
class SwordFactory(random: Random) extends WeaponFactory {

  /**
   * Creates a sword with randomly generated attributes.
   *
   * @param owner the optional owner of the sword
   * @return the newly created sword
   */
  override def createWeapon(owner: Option[Character]): Weapon = {
    val damage = 10 + random.nextInt(21)
    val weight = 5 + random.nextInt(11)
    new Sword("Sword", damage, weight, owner)
  }
}
