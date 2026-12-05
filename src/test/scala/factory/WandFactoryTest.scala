package cl.uchile.dcc
package factory

import munit.FunSuite
import units.BlackMage
import scala.util.Random

class WandFactoryTest extends FunSuite {
  private var factory: WeaponFactory = _
  private var blackMage: BlackMage = _

  override def beforeEach(context: BeforeEach): Unit = {
    factory = new WandFactory(new Random(42))
    blackMage = new BlackMage("BlackMage", 100, 20, 20, 100)
  }

  test("The factory creates a wand with valid attributes") {
    val weapon = factory.createWeapon(Some(blackMage))

    assertEquals(weapon.name, "Wand")
    assert(weapon.damage >= 5 && weapon.damage <= 15)
    assert(weapon.weight >= 3 && weapon.weight <= 8)
    assertEquals(weapon.owner, Some(blackMage))
    assert(weapon.magicDamageOption.isDefined)

    val magicDamage = weapon.magicDamageOption.get
    assert(magicDamage >= 20 && magicDamage <= 40)
  }

  test("The factory can create a wand without an owner") {
    val weapon = factory.createWeapon(None)
    assertEquals(weapon.owner, None)
  }

  test("The factory creates independent weapon instances") {
    val weapon1 = factory.createWeapon(Some(blackMage))
    val weapon2 = factory.createWeapon(Some(blackMage))
    assert(!(weapon1 eq weapon2))
  }
}
