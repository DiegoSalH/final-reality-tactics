package cl.uchile.dcc
package actions.spells

import units.{BlackMage, Enemy}
import items.weapons.Wand

import munit.FunSuite

class ThunderTest extends FunSuite{
  var thunderAction: Thunder = _
  var blackMage: BlackMage = _
  var wand: Wand = _

  override def beforeEach(context: BeforeEach): Unit = {
    thunderAction = new Thunder("Thunder strike")
    blackMage = new BlackMage(
      "Black Mage",
      maxHp = 60,
      defense = 10,
      weight = 5,
      maxMana = 100
    )
    wand = new Wand(
      "Wand",
      damage = 5,
      weight = 2,
      owner = None,
      magicDamage = 20
    )
  }

  test("A thunder action has a name") {
    assertEquals(thunderAction.name, "Thunder strike")
  }

  test("A black mage can cast thunder with a magical weapon") {
    val enemy = new Enemy(
      "Enemy",
      maxHp = 100,
      defense = 10,
      weight = 10,
      attack = 20
    )
    blackMage.equipWand(wand)

    val thunder = new Thunder("Thunder")
    blackMage.addAction(thunder)

    assertEquals(blackMage.weaponSlot, Some(wand))
    assertEquals(blackMage.mana, 100)

    println("weaponSlot outside = " + blackMage.weaponSlot)
    val result = blackMage.castThunder(enemy)

    assert(result)
    assertEquals(enemy.hp, 80)
    assertEquals(blackMage.mana, 80)
  }
}
