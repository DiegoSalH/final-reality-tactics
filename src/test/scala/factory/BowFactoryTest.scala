package cl.uchile.dcc
package factory

import munit.FunSuite
import units.Archer
import scala.util.Random

class BowFactoryTest extends FunSuite {

  private var factory: WeaponFactory = _
  private var archer: Archer = _

  override def beforeEach(context: BeforeEach): Unit = {
    factory = new BowFactory(new Random(42))
    archer = new Archer("Archer", 100, 20, 20)
  }

  test("The factory creates a bow with valid attributes") {
    val weapon = factory.createWeapon(Some(archer))

    assertEquals(weapon.name, "Bow")
    assert(weapon.damage >= 15 && weapon.damage <= 35)
    assert(weapon.weight >= 8 && weapon.weight <= 18)
    assertEquals(weapon.owner, Some(archer))
  }

  test("The factory can create a bow without an owner") {
    val weapon = factory.createWeapon(None)
    assertEquals(weapon.owner, None)
  }

  test("The factory creates independent weapon instances"){
    val weapon1 = factory.createWeapon(Some(archer))
    val weapon2 = factory.createWeapon(Some(archer))
    assert(!(weapon1 eq weapon2))
  }
}
