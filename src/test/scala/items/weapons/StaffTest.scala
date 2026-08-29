package cl.uchile.dcc
package items.weapons

import munit.FunSuite
import units.WhiteMage

class StaffTest extends munit.FunSuite {
  var staff: Staff = _
  var whiteMage: WhiteMage = _

  override def beforeEach(context: BeforeEach): Unit = {
    whiteMage = new WhiteMage("MagoBlanco", hp = 60, defense = 10, weight = 5, mana = 100)
    staff = new Staff("Baston", attack = 5, weight = 10, owner = whiteMage, magicAttack = 30)
  }

  test("A staff should have name, attack, weight, owner and magic attack") {
    assertEquals(staff.name, "Baston")
    assertEquals(staff.attack, 5)
    assertEquals(staff.weight, 10)
    assertEquals(staff.owner, whiteMage)
    assertEquals(staff.magicAttack, 30)
  }
  
}
