package cl.uchile.dcc
import unidades.Knight
import munit.FunSuite


class KnightTest extends munit.FunSuite {
  var knight: Knight = _

  override def beforeEach(context: BeforeEach): Unit = {
    knight = new Knight("Caballero", hp = 100, defense = 20, weight = 20)
  }

  test("Checking knight") {
    assertEquals(knight.name, "Caballero")
    assertEquals(knight.hp, 100)
    assertEquals(knight.defense, 20)
    assertEquals(knight.weight, 20)
  }

  test("A knight start with an empty weapon slot") {
    assertEquals(knight.weaponSlot, None)
  }

  test("A knight start with an empty inventory") {
    assert(knight.inventory.isEmpty)
  }

  test("Two same knights are equals") {
    val knight2 = new Knight("Caballero", hp = 100, defense = 20, weight = 20)
    assertEquals(knight, knight2)
  }
}
