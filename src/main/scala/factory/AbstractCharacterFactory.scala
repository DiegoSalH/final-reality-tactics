package cl.uchile.dcc
package factory

import units.Character
import actions.{Attack, Move, EquipWeapon, ConsumePotion}
import scala.util.Random

abstract class AbstractCharacterFactory(random: Random) extends CharacterFactory {

  protected def weaponFactories: List[WeaponFactory]
  protected def potionFactories: List[PotionFactory]
  protected def createBaseCharacter(name: String): Character

  protected def addSpecialActions(character: Character): Unit = {}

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
