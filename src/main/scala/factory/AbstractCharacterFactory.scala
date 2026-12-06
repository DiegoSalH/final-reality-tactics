package cl.uchile.dcc
package factory

import units.Character
import actions.{Attack, Move, EquipWeapon, ConsumePotion}
import scala.util.Random

/**
 * Provides a common creation process for characters and their resources.
 *
 * Implements the Template Method pattern to define the initialization
 * process, delegating character creation and resource selection rules
 * to concrete factories.
 *
 * This class is a client of WeaponFactory and PotionFactory.
 *
 * @param random the random number generator
 */
abstract class AbstractCharacterFactory(random: Random) extends CharacterFactory {

  /**
   * Returns the factories of weapons available during character creation.
   *
   * @return the list of compatible weapon factories
   */
  protected def weaponFactories: List[WeaponFactory]

  /**
   * Returns the factories of potions available during character creation.
   *
   * @return the list of compatible potion factories
   */
  protected def potionFactories: List[PotionFactory]

  /**
   * Creates a character with randomly generated attributes.
   *
   * @param name the name of the character
   * @return the character without its initial resources
   */
  protected def createBaseCharacter(name: String): Character

  /**
   * Adds character-specific actions to the created character.
   *
   * Subclasses may override this method to provide additional actions.
   * By default, no special actions are added.
   *
   * @param character the character receiving the additional actions
   */
  protected def addSpecialActions(character: Character): Unit = {}

  /**
   * Creates and initializes a character following the common creation process.
   *
   * Generates and equips a compatible weapon, adds two random potions
   * to the inventory and registers the available actions.
   *
   * @param name the name of the character
   * @return the initialized character
   */
  override def createCharacter(name: String): Character = {
    val character = createBaseCharacter(name)
    val weaponFactory = weaponFactories(random.nextInt(weaponFactories.size))
    val weapon = weaponFactory.createWeapon(Some(character))
    character.addItem(weapon)
    character.equipWeapon(weapon)

    val potions = (for (_ <- 1 to 2) yield {
      val potionFactory = potionFactories(random.nextInt(potionFactories.size))
      val potion = potionFactory.createPotion()
      character.addItem(potion)
      potion
    }).toList

    character.addAction(new Attack("Attack"))
    character.addAction(new Move("Move"))
    character.addAction(new EquipWeapon("Equip Weapon", List(weapon)))
    character.addAction(new ConsumePotion("Consume Potion", potions))

    addSpecialActions(character)
    character
  }
}
