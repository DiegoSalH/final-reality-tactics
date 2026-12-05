package cl.uchile.dcc
package factory


import units.{Character, Thief}
import scala.util.Random

class ThiefFactory(random: Random) extends AbstractCharacterFactory(random){
  override protected val weaponFactories: List[WeaponFactory] = List(
    new SwordFactory(random),
    new DaggerFactory(random)
  )

  override protected val potionFactories: List[PotionFactory] = List(
    new HealingPotionFactory(),
    new FortressPotionFactory()
  )

  override protected def createBaseCharacter(name: String): Character = {
    val maxHp = 70 + random.nextInt(31)
    val defense = 5 + random.nextInt(11)
    val weight = 10 + random.nextInt(11)
    new Thief(name, maxHp, defense, weight)
  }
}
