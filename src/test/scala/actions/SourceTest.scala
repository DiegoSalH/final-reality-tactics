package cl.uchile.dcc
package actions

import munit.FunSuite
import units.{Enemy, Knight}
import items.weapons.Sword

import cl.uchile.dcc.exceptions.DeadUnitException

class SourceTest extends FunSuite {
  var knight: Knight = _

  override def beforeEach(context: BeforeEach): Unit = {
    knight = new Knight(
      "Knight",
      maxHp = 100,
      defense = 20,
      weight = 10
    )
  }

  test("A game unit can be a source") {
    val source: Source = knight
    assertEquals(source, knight)
  }

  test("A source has a name") {
    val source: Source = knight
    assertEquals(source.name, "Knight")
  }

  test("A source has a list of available actions") {
    val source: Source = knight
    assert(source.actions.isEmpty)
  }

  test("A source cannot find an action it does not have") {
    val source: Source = knight
    assertEquals(source.findAction("Attack"), None)
  }

  test("A source can find one of its action by name") {
    val attack = new Attack("Attack")
    knight.addAction(attack)
    assertEquals(knight.findAction("Attack"), Some(attack))
  }

  test("A source can execute an attack on a target") {
    val attack = new Attack("Attack")
    knight.addAction(attack)

    val sword = new Sword(
      "Sword",
      damage = 30,
      weight = 10,
      owner = Some(knight)
    )

    knight.equipWeapon(sword)
    class TestTarget extends Target {
      var receivedAttack: Boolean = false

      override def receiveAttack(damage: Int): Boolean = {
        receivedAttack = true
        true
      }
    }

    val target = new TestTarget()

    val result = knight.doAction(attack, target)

    assert(result)
    assert(target.receivedAttack)
  }

  test("A defeated unit cannot perform actions") {
    val attack = new Attack("Attack")
    knight.addAction(attack)
    knight.receiveDamage(100)

    val enemy = Enemy(
      "Enemy",
      maxHp = 100,
      defense = 10,
      weight = 10,
      attack = 20
    )

    val exception = intercept[DeadUnitException] {
      knight.doAction(attack, enemy)
    }

    assertEquals(exception.getMessage, "A defeated unit cannot perform actions")
    assertEquals(enemy.hp, 100)
  }

}
