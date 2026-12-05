package cl.uchile.dcc
package factory

import munit.FunSuite
import units.Knight
import scala.util.Random

class SwordFactoryTest extends FunSuite {
  private var factory: WeaponFactory = _
  private var knight: Knight = _

  override def beforeEach(context: BeforeEach): Unit = {
    factory = new SwordFactory(new Random(42))
    knight = new Knight("Knight", 100, 20, 20)
  }

  test("The factory creates a sword with valid attributes") {
    val weapon = factory.createWeapon(Some(knight))

    assertEquals(weapon.name, "Sword")
    assert(weapon.damage >= 10 && weapon.damage <= 30)
    assert(weapon.weight >= 5 && weapon.weight <= 15)
    assertEquals(weapon.owner, Some(knight))
  }

  test("The factory can create a sword without an owner") {
    val weapon = factory.createWeapon(None)

    assertEquals(weapon.owner, None)
  }

  test("The factory creates independent weapon instances") {
    val weapon1 = factory.createWeapon(Some(knight))
    val weapon2 = factory.createWeapon(Some(knight))

    assert(!(weapon1 eq weapon2))
  }
}