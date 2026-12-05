package cl.uchile.dcc
package factory

import items.weapons.{Sword, Weapon}
import units.Character
import scala.util.Random

class SwordFactory(random: Random) extends WeaponFactory {

  override def createWeapon(owner: Option[Character]): Weapon = {
    val damage = 10 + random.nextInt(21)
    val weight = 5 + random.nextInt(11)
    new Sword("Sword", damage, weight, owner)
  }
}
