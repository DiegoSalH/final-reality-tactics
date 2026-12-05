package cl.uchile.dcc
package factory

import items.weapons.{Dagger, Weapon}
import units.Character
import scala.util.Random

class DaggerFactory(random: Random) extends WeaponFactory {
  override def createWeapon(owner: Option[Character]): Weapon = {
    val damage = 5 + random.nextInt(16)
    val weight = 2 + random.nextInt(7)
    new Dagger("Dagger", damage, weight, owner)
  }
}
