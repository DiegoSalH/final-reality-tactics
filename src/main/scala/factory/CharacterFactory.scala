package cl.uchile.dcc
package factory

import units.Character

trait CharacterFactory {
  def createCharacter(name: String): Character
}
