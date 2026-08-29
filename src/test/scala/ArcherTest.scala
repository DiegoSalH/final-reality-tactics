package cl.uchile.dcc
import unidades.Archer
import munit.FunSuite

class ArcherTest extends munit.FunSuite {
  var archer: Archer = _

  override def beforeEach(context: BeforeEach): Unit = {
    archer = new Archer("Arquero", hp = 100, defense = 20, weight = 20)
  }

  test("Checking archer") {
    assertEquals(archer.name, "Arquero")
    assertEquals(archer.hp, 100)
    assertEquals(archer.defense, 20)
    assertEquals(archer.weight, 20)
  }

  test("An archer start with an empty weapon slot") {
    assertEquals(archer.weaponSlot, None)
  }

  test("An archer start with an empty inventory") {
    assert(archer.inventory.isEmpty)
  }

  test("Two same archers are equals") {
    val archer2 = new Archer("Arquero", hp = 100, defense = 20, weight = 20)
    assertEquals(archer, archer2)
  }
}
