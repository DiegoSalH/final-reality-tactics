package cl.uchile.dcc
package units

import munit.FunSuite

class EnemyTest extends munit.FunSuite {
  var enemy: Enemy = _

  override def beforeEach(context: BeforeEach): Unit = {
    enemy = new Enemy("Enemigo", hp = 60, attack = 20, defense = 10, weight = 5)
  }

  test("An Enemy should have attributes") {
    assertEquals(enemy.name, "Enemigo")
    assertEquals(enemy.hp, 60)
    assertEquals(enemy.attack, 20)
    assertEquals(enemy.defense, 10)
    assertEquals(enemy.weight, 5)
  }

  test("Two enemies with the same stats are equals") {
    val enemy2 = new Enemy("Enemigo", hp = 60, attack = 20, defense = 10, weight = 5)
    assertEquals(enemy, enemy2)
  }
}
