package cl.uchile.dcc
package actions

import items.weapons.Sword
import units.{Enemy, Knight}
import munit.FunSuite

class AttackTest extends FunSuite {
  var attack: Attack = _

  override def beforeEach(context: BeforeEach): Unit = {
    attack = new Attack("Golpe")
  }

  test("An attack should have a name") {
    assertEquals(attack.name, "Golpe")
  }

  test("An attack deals attack damage minus target defense") {
    val knight = new Knight(
      "Knight",
      maxHp = 100,
      defense = 20,
      weight = 10
    )

    val enemy = new Enemy(
      "Enemy",
      maxHp = 100,
      defense = 10,
      weight = 10,
      attack = 20
    )

    val sword = new Sword(
      "Sword",
      damage = 30,
      weight = 5,
      owner = None
    )

    knight.equipSword(sword)

    knight.addAction(attack)

    val result = knight.doAction(attack, enemy)

    assert(result)
    assertEquals(enemy.hp, 80)
  }

  test("An enemy can attack another unit") {
    val attacker = new Enemy(
      "Enemy",
      maxHp = 100,
      defense = 10,
      weight = 10,
      attack = 20
    )
    val target = new Enemy(
      "Target",
      maxHp = 100,
      defense = 10,
      weight = 10,
      attack = 15
    )
    val attackAction = new Attack("Attack")
    attacker.addAction(attackAction)
    val result = attacker.doAction(attackAction, target)
    assert(result)
    assertEquals(target.hp, 80)
  }
}
