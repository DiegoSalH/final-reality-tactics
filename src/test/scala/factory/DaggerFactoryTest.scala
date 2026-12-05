package cl.uchile.dcc
package factory

import munit.FunSuite
import units.Knight
import scala.util.Random

class DaggerFactoryTest extends FunSuite {

  private var factory: WeaponFactory = _
  private var knight: Knight = _

  override def beforeEach(context: BeforeEach): Unit = {
    factory = new DaggerFactory(new Random(42))
    knight = new Knight("Knight", 100, 20, 20)
  }

  test("The factory creates a dagger with valid attributes"){
    val weapon = factory.createWeapon(Some(knight))
    assertEquals(weapon.name, "Dagger")
    assert(weapon.damage >= 5 && weapon.damage <= 20)
    assert(weapon.weight >= 2 && weapon.weight <= 8)
    assertEquals(weapon.owner, Some(knight))
  }

  test("The factory can create a dagger without an owner") {
    val weapon = factory.createWeapon(None)
    assertEquals(weapon.owner, None)
  }

  test("The factory creates independent weapon instances") {
    val weapon1 = factory.createWeapon(Some(knight))
    val weapon2 = factory.createWeapon(Some(knight))
    assert(!(weapon1 eq weapon2))
  }

}
