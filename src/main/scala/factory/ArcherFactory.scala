package cl.uchile.dcc
package factory


import units.{Character, Archer}
import scala.util.Random

class ArcherFactory(random: Random) extends AbstractCharacterFactory(random) {
  override protected val weaponFactories: List[WeaponFactory] = List(
    new SwordFactory(random),
    new BowFactory(random),
    new WandFactory(random)
  )

  override protected val potionFactories: List[PotionFactory] = List(
    new HealingPotionFactory(),
    new FortressPotionFactory()
  )

  override protected def createBaseCharacter(name: String): Character = {
    val maxHp = 80 + random.nextInt(41)
    val defense = 10 + random.nextInt(11)
    val weight = 15 + random.nextInt(11)
    new Archer(name, maxHp, defense, weight)
  }
}
