package cl.uchile.dcc
package actions

import units.{Enemy, Knight}

import munit.FunSuite

class TargetTest extends FunSuite {
  var knight: Knight = _

  override def beforeEach(context: BeforeEach): Unit = {
    knight = new Knight(
      "Knight",
      maxHp = 100,
      defense = 20,
      weight = 10
    )
  }

  test("A game unit can be a target") {
    val enemy = new Enemy(
      "Enemy",
      maxHp = 100,
      defense = 10,
      weight = 10,
      attack = 20
    )
    val target: Target = enemy
    assertEquals(target, enemy)
  }
}
