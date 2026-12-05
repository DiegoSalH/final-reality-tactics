package cl.uchile.dcc
package factory

import units.{Character, Knight}
import scala.util.Random
import actions.{Attack, Move, EquipWeapon, ConsumePotion}

class KnightFactory(random: Random) extends AbstractCharacterFactory(random) {

  override protected val weaponFactories: List[WeaponFactory] = List(
    new SwordFactory(random), new DaggerFactory(random), new BowFactory(random)
  )
  override protected val potionFactories: List[PotionFactory] = List(
    new HealingPotionFactory(), new FortressPotionFactory()
  )
  override protected def createBaseCharacter(name: String): Character = {
    val maxHp = 100 + random.nextInt(51)
    val defense = 15 + random.nextInt(16)
    val weight = 20 + random.nextInt(16)

    new Knight(name, maxHp, defense, weight)
  }
}
