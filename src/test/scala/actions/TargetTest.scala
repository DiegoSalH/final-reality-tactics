package cl.uchile.dcc
package actions

import units.{Enemy, Knight}
import items.weapons.Sword
import map.Panel

import cl.uchile.dcc.exceptions.{DefeatedTargetException, InvalidWeaponException}
import munit.FunSuite

class TargetTest extends FunSuite {
  var enemy: Enemy = _
  var knight: Knight = _

  override def beforeEach(context: BeforeEach): Unit = {
    enemy = new Enemy(
      "Enemy",
      maxHp = 100,
      defense = 10,
      weight = 10,
      attack = 20
    )

    knight = new Knight(
      "Knight",
      maxHp = 100,
      defense = 20,
      weight = 10
    )

  }

  test("A game unit can be a target") {
    val target: Target = enemy
    assertEquals(target, enemy)
  }

  test("A game unit can receive an attack") {

    val result = enemy.receiveAttack(20)

    assertEquals(enemy.hp, 90)
    assert(result)
  }

  test("A character without a weapon cannot attack") {
    val attack = new Attack("Attack")
    knight.addAction(attack)

    val exception = intercept[InvalidWeaponException] {
      knight.doAction(attack, enemy)
    }

    assertEquals(exception.getMessage, "A character must have a weapon to attack")
    assertEquals(enemy.hp, 100)
  }

  test("A character with a weapon can attack") {
    val attack = new Attack("Attack")
    knight.addAction(attack)
    val sword = new Sword(
      "Sword",
      damage = 30,
      weight = 10,
      owner = Some(knight)
    )
    knight.equipWeapon(sword)
    val result = knight.doAction(attack, enemy)
    assert(result)
  }

  test("A unit starts without a current panel") {
    assertEquals(knight.currentPanel, None)
  }

  test("A unit can update its current panel") {
    val panel = new Panel(0, 0)

    knight.setCurrentPanel(Some(panel))

    assertEquals(knight.currentPanel, Some(panel))
  }

  test("A defeated unit cannot receive actions") {
    enemy.receiveDamage(100)
    val exception = intercept[DefeatedTargetException] {
      enemy.receiveAttack(20)
    }

    assertEquals(exception.getMessage, "A defeated unit cannot receive actions")
    assertEquals(enemy.hp, 0)
  }

}
