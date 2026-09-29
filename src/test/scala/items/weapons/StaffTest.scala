package cl.uchile.dcc
package items.weapons

import munit.FunSuite
import units.WhiteMage

class StaffTest extends FunSuite {
  var staff: Staff = _
  var whiteMage: WhiteMage = _

  override def beforeEach(context: BeforeEach): Unit = {
    whiteMage = new WhiteMage("MagoBlanco", maxHp = 60, defense = 10, weight = 5, maxMana = 100)
    staff = new Staff("Baston", damage = 5, weight = 10, owner = Some(whiteMage), magicDamage = 30)
  }

  test("A staff should have name, damage, weight, owner and magic damage") {
    assertEquals(staff.name, "Baston")
    assertEquals(staff.damage, 5)
    assertEquals(staff.weight, 10)
    assertEquals(staff.owner, Some(whiteMage))
    assertEquals(staff.magicDamage, 30)
  }
  
}
