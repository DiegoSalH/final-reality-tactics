package cl.uchile.dcc
package factory

import items.weapons.{Staff, Weapon}
import units.Character
import scala.util.Random

class StaffFactory (random: Random) extends WeaponFactory {
  override def createWeapon(owner: Option[Character]): Weapon = {
    val damage = 10 + random.nextInt(11)
    val weight = 10 + random.nextInt(11)
    val magicDamage = 30 + random.nextInt(21)

    new Staff("Staff", damage, weight, owner, magicDamage)
  }
}
