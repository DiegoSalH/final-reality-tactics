package cl.uchile.dcc
package factory

import units.{Character, WhiteMage}
import actions.spells.{Heal, Purify}
import scala.util.Random

/**
 * Factory responsible for creating white mages with random attributes,
 * compatible initial resources and white magic spells.
 *
 * @param random the random number generator
 */
class WhiteMageFactory(random: Random) extends AbstractCharacterFactory(random){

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
   * Creates a white mage with random health, defense, weight and mana.
   *
   * @param name the name of the white mage
   * @return the newly created white mage without initial resources
   */
  override protected def createBaseCharacter(name: String): Character = {
    val maxHp = 70 + random.nextInt(41)
    val defense = 10 + random.nextInt(11)
    val weight = 10 + random.nextInt(11)
    val maxMana = 80 + random.nextInt(41)
    new WhiteMage(name, maxHp, defense, weight, maxMana)
  }

  /**
   * Registers the Heal and Purify spells.
   *
   * @param character the character receiving the spells
   */
  override protected def addSpecialActions(character: Character): Unit = {
    character.addAction(new Heal("Heal"))
    character.addAction(new Purify("Purify"))
  }
}
