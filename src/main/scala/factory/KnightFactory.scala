package cl.uchile.dcc
package factory

import units.{Character, Knight}
import scala.util.Random

/**
 * Factory responsible for creating knights with random attributes
 * and compatible initial resources.
 *
 * @param random the random number generator
 */
class KnightFactory(random: Random) extends AbstractCharacterFactory(random) {

  /** The compatible weapon factories used during initialization. */
  override protected val weaponFactories: List[WeaponFactory] = List(
    new SwordFactory(random), new DaggerFactory(random), new BowFactory(random)
  )

  /** The compatible potion factories used during initialization. */
  override protected val potionFactories: List[PotionFactory] = List(
    new HealingPotionFactory(), new FortressPotionFactory()
  )

  /**
   * Creates a knight with random health, defense and weight.
   *
   * @param name the name of the knight
   * @return the newly created knight without initial resources
   */
  override protected def createBaseCharacter(name: String): Character = {
    val maxHp = 100 + random.nextInt(51)
    val defense = 15 + random.nextInt(16)
    val weight = 20 + random.nextInt(16)

    new Knight(name, maxHp, defense, weight)
  }
}
