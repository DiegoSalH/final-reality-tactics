package cl.uchile.dcc
package factory

import items.weapons.{Staff, Weapon}
import units.Character
import scala.util.Random

/**
 * Factory responsible for creating magical staffs with random physical
 * damage, magical damage and weight.
 *
 * @param random the random number generator
 */
class StaffFactory (random: Random) extends WeaponFactory {

  /**
   * Creates a staff with randomly generated attributes.
   *
   * @param owner the optional owner of the staff
   * @return the newly created staff
   */
  override def createWeapon(owner: Option[Character]): Weapon = {
    val damage = 10 + random.nextInt(11)
    val weight = 10 + random.nextInt(11)
    val magicDamage = 30 + random.nextInt(21)

    new Staff("Staff", damage, weight, owner, magicDamage)
  }
}
