package cl.uchile.dcc
package factory

import items.weapons.{Bow, Weapon}
import units.Character
import scala.util.Random

/**
 * Factory responsible for creating bows with random damage and weight.
 *
 * @param random the random number generator
 */
class BowFactory(random: Random) extends WeaponFactory {

  /**
   * Creates a bow with randomly generated attributes.
   *
   * @param owner the optional owner of the bow
   * @return the newly created bow
   */
  override def createWeapon(owner: Option[Character]): Weapon = {
    val damage = 15 + random.nextInt(21)
    val weight = 8 + random.nextInt(11)

    new Bow("Bow", damage, weight, owner)
  }

}
