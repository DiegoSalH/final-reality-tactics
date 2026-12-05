package cl.uchile.dcc
package factory

import units.{Character, WhiteMage}
import actions.spells.{Heal, Purify}
import scala.util.Random


class WhiteMageFactory(random: Random) extends AbstractCharacterFactory(random){
  override protected val weaponFactories: List[WeaponFactory] = List(
    new WandFactory(random),
    new StaffFactory(random)
  )

  override protected val potionFactories: List[PotionFactory] = List(
    new HealingPotionFactory(),
    new FortressPotionFactory(),
    new ManaPotionFactory(),
    new MagicStrengthPotionFactory()
  )

  override protected def createBaseCharacter(name: String): Character = {
    val maxHp = 70 + random.nextInt(41)
    val defense = 10 + random.nextInt(11)
    val weight = 10 + random.nextInt(11)
    val maxMana = 80 + random.nextInt(41)
    new WhiteMage(name, maxHp, defense, weight, maxMana)
  }

  override protected def addSpecialActions(character: Character): Unit = {
    character.addAction(new Heal("Heal"))
    character.addAction(new Purify("Purify"))
  }
}
