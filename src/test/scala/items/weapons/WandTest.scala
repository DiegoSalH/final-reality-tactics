package cl.uchile.dcc
package items.weapons

import munit.FunSuite
import units.BlackMage

class WandTest extends munit.FunSuite {
  var wand: Wand = _
  var blackMage: BlackMage = _

  override def beforeEach(context: BeforeEach): Unit = {
    blackMage = new BlackMage("MagoNegro", hp = 60, defense = 10, weight = 5, mana = 100)
    wand = new Wand("Varita", attack = 3, weight = 10, owner = blackMage, magicAttack = 20)
  }

  test("A wand should have name, attack, weight, owner and magic attack") {
    assertEquals(wand.name, "Varita")
    assertEquals(wand.attack, 3)
    assertEquals(wand.weight, 10)
    assertEquals(wand.owner, blackMage)
    assertEquals(wand.magicAttack, 20)
  }
  
}
