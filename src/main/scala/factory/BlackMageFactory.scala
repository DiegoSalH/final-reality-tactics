package cl.uchile.dcc
package factory

import units.{Character, BlackMage}
import actions.spells.{Thunder, Meteorite}
import scala.util.Random

class BlackMageFactory(random: Random) extends AbstractCharacterFactory(random) {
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
    val maxHp = 60 + random.nextInt(41)
    val defense = 5 + random.nextInt(11)
    val weight = 10 + random.nextInt(11)
    val maxMana = 80 + random.nextInt(41)

    new BlackMage(name, maxHp, defense, weight, maxMana)
  }

  override protected def addSpecialActions(character: Character): Unit = {
    character.addAction(new Thunder("Thunder"))
    character.addAction(new Meteorite("Meteorite"))
  }
}
