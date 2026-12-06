package cl.uchile.dcc
package factory

import units.Character

/**
 * Defines the common interface for character factories.
 *
 * Encapsulates character creation and the initialization of their resources.
 * The main client of this interface is GameController, which uses
 * character factories to generate the units of each player.
 */
trait CharacterFactory {

  /**
   * Creates a character with randomly generated attributes
   * and initial resources.
   *
   * @param name the name of the character
   * @return the newly created character
   */
  def createCharacter(name: String): Character
}
