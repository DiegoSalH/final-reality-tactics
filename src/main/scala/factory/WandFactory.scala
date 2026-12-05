package cl.uchile.dcc
package factory

import items.weapons.{Wand, Weapon}
import units.Character
import scala.util.Random

class WandFactory(random: Random) extends WeaponFactory {
  override def createWeapon(owner: Option[Character]): Weapon = {
    val damage = 5 + random.nextInt(11)
    val weight = 3 + random.nextInt(6)
    val magicDamage = 20 + random.nextInt(21)
    new Wand("Wand", damage, weight, owner, magicDamage)
  }
}
