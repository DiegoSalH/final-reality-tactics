package cl.uchile.dcc
package units

import munit.FunSuite
import observer.{Observer, Subject}

class UnitDefeatTest extends FunSuite {

  private var enemy: Enemy = _
  private var observer: TestObserver = _

  override def beforeEach(context: BeforeEach): Unit = {
    enemy = new Enemy("Enemy", maxHp = 60, attack = 20, defense = 10, weight = 5)
    observer = new TestObserver
    enemy.attach(observer)
  }

  private class TestObserver extends Observer[GameUnit] {

    var defeatedUnits: List[GameUnit] = Nil

    override def update(subject: Subject[GameUnit], event: GameUnit): Unit = {
      defeatedUnits = defeatedUnits :+ event
    }
  }

  test("A unit does not notify observers if it survives damage") {
    enemy.receiveDamage(20)

    assertEquals(enemy.hp, 40)
    assert(observer.defeatedUnits.isEmpty)
  }

  test("A unit notifies observers when defeated") {
    enemy.receiveDamage(60)

    assertEquals(enemy.hp, 0)
    assertEquals(observer.defeatedUnits, List[GameUnit](enemy))
  }

  test("A defeated unit does not notify observers again") {
    enemy.receiveDamage(60)
    enemy.receiveDamage(20)

    assertEquals(observer.defeatedUnits, List[GameUnit](enemy))
  }
}
