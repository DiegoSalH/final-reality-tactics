package cl.uchile.dcc
package items.weapons

import munit.FunSuite
import units.BlackMage

class WandTest extends FunSuite {
  var wand: Wand = _
  var blackMage: BlackMage = _

  override def beforeEach(context: BeforeEach): Unit = {
    blackMage = new BlackMage("MagoNegro", maxHp = 60, defense = 10, weight = 5, maxMana = 100)
    wand = new Wand("Varita", damage = 3, weight = 10, owner = Some(blackMage), magicDamage = 20)
  }

  test("A wand should have name, damage, weight, owner and magic damage") {
    assertEquals(wand.name, "Varita")
    assertEquals(wand.damage, 3)
    assertEquals(wand.weight, 10)
    assertEquals(wand.owner, Some(blackMage))
    assertEquals(wand.magicDamage, 20)
  }
  
}
