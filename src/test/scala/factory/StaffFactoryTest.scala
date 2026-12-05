package cl.uchile.dcc
package factory

import munit.FunSuite
import units.WhiteMage
import scala.util.Random

class StaffFactoryTest extends FunSuite {
  private var factory: WeaponFactory = _
  private var whiteMage: WhiteMage = _

  override def beforeEach(context: BeforeEach): Unit = {
    factory = new StaffFactory(new Random(42))
    whiteMage = new WhiteMage("WhiteMage", 100, 20, 20, 100)
  }

  test("The factory creates a staff with valid attributes") {
    val weapon = factory.createWeapon(Some(whiteMage))

    assertEquals(weapon.name, "Staff")
    assert(weapon.damage >= 10 && weapon.damage <= 20)
    assert(weapon.weight >= 10 && weapon.weight <= 20)
    assertEquals(weapon.owner, Some(whiteMage))
    assert(weapon.magicDamageOption.isDefined)

    val magicDamage = weapon.magicDamageOption.get
    assert(magicDamage >= 30 && magicDamage <= 50)
  }

  test("The factory can create a staff without an owner") {
    val weapon = factory.createWeapon(None)
    assertEquals(weapon.owner, None)
  }

  test("The factory creates independent weapon instances") {
    val weapon1 = factory.createWeapon(Some(whiteMage))
    val weapon2 = factory.createWeapon(Some(whiteMage))
    assert(!(weapon1 eq weapon2))
  }
}
