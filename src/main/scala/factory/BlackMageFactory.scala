package cl.uchile.dcc
package factory

import units.{Character, BlackMage}
import actions.spells.{Thunder, Meteorite}
import scala.util.Random

/**
 * Factory responsible for creating black mages with random attributes,
 * compatible initial resources and black magic spells.
 *
 * @param random the random number generator
 */
class BlackMageFactory(random: Random) extends AbstractCharacterFactory(random) {

  /** The compatible weapon factories used during initialization. */
  override protected val weaponFactories: List[WeaponFactory] = List(
    new WandFactory(random),
    new StaffFactory(random)
  )

  /** The compatible potion factories used during initialization. */
  override protected val potionFactories: List[PotionFactory] = List(
    new HealingPotionFactory(),
    new FortressPotionFactory(),
    new ManaPotionFactory(),
    new MagicStrengthPotionFactory()
  )

  /**
   * Creates a black mage with random health, defense, weight and mana.
   *
   * @param name the name of the black mage
   * @return the newly created black mage without initial resources
   */
  override protected def createBaseCharacter(name: String): Character = {
    val maxHp = 60 + random.nextInt(41)
    val defense = 5 + random.nextInt(11)
    val weight = 10 + random.nextInt(11)
    val maxMana = 80 + random.nextInt(41)

    new BlackMage(name, maxHp, defense, weight, maxMana)
  }

  /**
   * Registers the Thunder and Meteorite spells.
   *
   * @param character the character receiving the spells
   */
  override protected def addSpecialActions(character: Character): Unit = {
    character.addAction(new Thunder("Thunder"))
    character.addAction(new Meteorite("Meteorite"))
  }
}
