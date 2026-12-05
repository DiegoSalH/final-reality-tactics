package cl.uchile.dcc
package factory

import items.weapons.{Bow, Weapon}
import units.Character
import scala.util.Random

class BowFactory(random: Random) extends WeaponFactory {

  override def createWeapon(owner: Option[Character]): Weapon = {
    val damage = 15 + random.nextInt(21)
    val weight = 8 + random.nextInt(11)

    new Bow("Bow", damage, weight, owner)
  }

}
