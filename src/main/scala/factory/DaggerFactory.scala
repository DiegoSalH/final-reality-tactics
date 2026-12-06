package cl.uchile.dcc
package factory

import items.weapons.{Dagger, Weapon}
import units.Character
import scala.util.Random

/**
 * Factory responsible for creating daggers with random damage and weight.
 *
 * @param random the random number generator
 */
class DaggerFactory(random: Random) extends WeaponFactory {

  /**
   * Creates a dagger with randomly generated attributes.
   *
   * @param owner the optional owner of the dagger
   * @return the newly created dagger
   */
  override def createWeapon(owner: Option[Character]): Weapon = {
    val damage = 5 + random.nextInt(16)
    val weight = 2 + random.nextInt(7)
    new Dagger("Dagger", damage, weight, owner)
  }
}
