package cl.uchile.dcc
package units

import munit.FunSuite

class EnemyTest extends FunSuite {
  var enemy: Enemy = _

  override def beforeEach(context: BeforeEach): Unit = {
    enemy = new Enemy("Enemigo", maxHp = 60, attack = 20, defense = 10, weight = 5)
  }

  test("An Enemy should have attributes") {
    assertEquals(enemy.name, "Enemigo")
    assertEquals(enemy.hp, 60)
    assertEquals(enemy.attack, 20)
    assertEquals(enemy.defense, 10)
    assertEquals(enemy.weight, 5)
  }

  test("An enemy receives damage") {
    enemy.receiveDamage(30)
    assertEquals(enemy.hp, 30)
  }

  test("Health cannot go below zero") {
    enemy.receiveDamage(150)
    assertEquals(enemy.hp, 0)
  }

  test("An enemy can recover health") {
    enemy.receiveDamage(50)
    enemy.heal(20)
    assertEquals(enemy.hp, 30)
  }

  test("Health cannot exceed maximum health") {
    enemy.receiveDamage(20)
    enemy.heal(100)
    assertEquals(enemy.hp, enemy.maxHp)
  }

  test("Negative damage and healing are ignored") {
    enemy.receiveDamage(-20)
    assertEquals(enemy.hp, 60)

    enemy.receiveDamage(40)
    enemy.heal(-20)
    assertEquals(enemy.hp, 20)
  }

  test("An enemy action bar maximum is equal to its weight") {
    assertEquals(enemy.actionBarMax, 5.0)
  }

  test("An enemy can receive an attack") {
    val result = enemy.receiveAttack(20)

    assert(result)
    assertEquals(enemy.hp, 50)
  }
}
