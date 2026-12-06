package cl.uchile.dcc
package factory


import units.{Character, Thief}
import scala.util.Random

/**
 * Factory responsible for creating thieves with random attributes
 * and compatible initial resources.
 *
 * @param random the random number generator
 */
class ThiefFactory(random: Random) extends AbstractCharacterFactory(random){

  /** The compatible weapon factories used during initialization. */
  override protected val weaponFactories: List[WeaponFactory] = List(
    new SwordFactory(random),
    new DaggerFactory(random)
  )

  /** The compatible potion factories used during initialization. */
  override protected val potionFactories: List[PotionFactory] = List(
    new HealingPotionFactory(),
    new FortressPotionFactory()
  )

  /**
   * Creates a thief with random health, defense and weight.
   *
   * @param name the name of the thief
   * @return the newly created thief without initial resources
   */
  override protected def createBaseCharacter(name: String): Character = {
    val maxHp = 70 + random.nextInt(31)
    val defense = 5 + random.nextInt(11)
    val weight = 10 + random.nextInt(11)
    new Thief(name, maxHp, defense, weight)
  }
}
