package cl.uchile.dcc
package factory


import units.{Character, Archer}
import scala.util.Random

/**
 * Factory responsible for creating archers with random attributes
 * and compatible initial resources.
 *
 * @param random the random number generator
 */
class ArcherFactory(random: Random) extends AbstractCharacterFactory(random) {

  /** The compatible weapon factories used during initialization. */
  override protected val weaponFactories: List[WeaponFactory] = List(
    new SwordFactory(random),
    new BowFactory(random),
    new WandFactory(random)
  )

  /** The compatible potion factories used during initialization. */
  override protected val potionFactories: List[PotionFactory] = List(
    new HealingPotionFactory(),
    new FortressPotionFactory()
  )

  /**
   * Creates an archer with random health, defense and weight.
   *
   * @param name the name of the archer
   * @return the newly created archer without initial resources
   */
  override protected def createBaseCharacter(name: String): Character = {
    val maxHp = 80 + random.nextInt(41)
    val defense = 10 + random.nextInt(11)
    val weight = 15 + random.nextInt(11)
    new Archer(name, maxHp, defense, weight)
  }
}
