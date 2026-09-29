package cl.uchile.dcc
package combat

import units.Enemy
import munit.FunSuite

class TurnSchedulerTest extends FunSuite{
  var scheduler: TurnScheduler = _
  var enemy: Enemy = _


  override def beforeEach(context: BeforeEach): Unit = {
    scheduler = new TurnScheduler()
    enemy = new Enemy(
      "Enemy",
      maxHp = 100,
      defense = 10,
      weight = 5,
      attack = 20
    )
  }

  test("The scheduler can calculate the maximum action bar of a unit that is in it") {
    scheduler.addUnit(enemy)
    assertEquals(scheduler.actionBarMax(enemy), Some(5.0))
  }

  test("The maximum action bar of a unit that is not in the scheduler is not available") {
    assertEquals(scheduler.actionBarMax(enemy), None)
  }

  test("The scheduler starts without units") {
    assert(scheduler.units.isEmpty)
  }

  test("A unit can be added to the scheduler") {
    scheduler.addUnit(enemy)
    assert(scheduler.units.contains(enemy))
  }

  test("A unit can be removed from the scheduler") {
    scheduler.addUnit(enemy)
    scheduler.removeUnit(enemy)
    assert(!scheduler.units.contains(enemy))
  }

  test("The same unit cannot be added twice") {
    scheduler.addUnit(enemy)
    scheduler.addUnit(enemy)
    assertEquals(scheduler.units.count(_==enemy), 1)
  }

  test("A new unit starts with 0.0 in it's action bar") {
    scheduler.addUnit(enemy)
    assertEquals(scheduler.actionBar(enemy), Some(0.0))
  }

  test("The action bar of a unit that is not in the scheduler is not available"){
    assertEquals(scheduler.actionBar(enemy), None)
  }

  test("The action bar of a registered unit can be reset") {
    scheduler.addUnit(enemy)
    scheduler.increaseActionBars(10.0)
    assertEquals(scheduler.actionBar(enemy), Some(10.0))

    scheduler.resetActionBar(enemy)
    assertEquals(scheduler.actionBar(enemy), Some(0.0))
  }

  test("Resetting a unit that is not in the scheduler, does nothing") {
    scheduler.resetActionBar(enemy)
    assert(!scheduler.units.contains(enemy))
    assertEquals(scheduler.actionBar(enemy), None)
  }

  test("All units in the scheduler bar are incresed") {
    val otherEnemy = new Enemy(
      "Enemy2",
      maxHp = 10,
      defense = 10,
      weight = 8,
      attack = 10
    )

    scheduler.addUnit(enemy)
    scheduler.addUnit(otherEnemy)
    scheduler.increaseActionBars(10.0)
    assertEquals(scheduler.actionBar(enemy), Some(10.0))
    assertEquals(scheduler.actionBar(otherEnemy), Some(10.0))
  }

  test("Action bar increases are cumulative") {
    scheduler.addUnit(enemy)
    scheduler.increaseActionBars(10.0)
    scheduler.increaseActionBars(10.0)
    assertEquals(scheduler.actionBar(enemy), Some(20.0))
  }

  test("Negative increases are ignored") {
    scheduler.addUnit(enemy)
    scheduler.increaseActionBars(-10.0)
    assertEquals(scheduler.actionBar(enemy), Some(0.0))
  }

  test("A unit has not completed it's action bar below it's minimum") {
    scheduler.addUnit(enemy)
    scheduler.increaseActionBars(3.0)
    assertEquals(scheduler.completedActionBar(enemy), Some(false))
  }

  test("A unit completed it's action bar when it reaches or exceeds the maximum") {
    scheduler.addUnit(enemy)
    scheduler.increaseActionBars(20.0)
    assertEquals(scheduler.completedActionBar(enemy), Some(true))
  }

  test("A unit that isn't in the scheduler has no action bar completition") {
    assertEquals(scheduler.completedActionBar(enemy), None)
  }

  test("Completed units its empty when no unit has completed its action bar") {
    scheduler.addUnit(enemy)
    scheduler.increaseActionBars(2.0)
    assert(scheduler.completedUnits.isEmpty)
  }

  test("Completed units contains only units that has completed their action bar") {
    val otherEnemy = new Enemy(
      "Enemy2",
      maxHp = 10,
      defense = 10,
      weight = 10,
      attack = 10
    )

    scheduler.addUnit(enemy)
    scheduler.addUnit(otherEnemy)

    scheduler.increaseActionBars(8.0)
    assertEquals(scheduler.completedUnits, List(enemy))
  }

  test("Completed units are ordered bu action bar excess from highest to lower") {
    val otherEnemy = new Enemy(
      "Enemy2",
      maxHp = 10,
      defense = 10,
      weight = 8,
      attack = 10
    )
    val otherEnemy2 = new Enemy(
      "Enemy3",
      maxHp = 10,
      defense = 10,
      weight = 10,
      attack = 10
    )

    scheduler.addUnit(enemy)
    scheduler.addUnit(otherEnemy)
    scheduler.addUnit(otherEnemy2)

    scheduler.increaseActionBars(15.0)
    assertEquals(scheduler.completedUnits, List(enemy, otherEnemy, otherEnemy2))
  }

  test("Next unit is None when no unit has completed its action bar") {
    scheduler.addUnit(enemy)
    assertEquals(scheduler.nextUnit, None)
  }

  test("Next unit is the completed unit with the highest excess") {
    val otherEnemy = new Enemy(
      "Enemy2",
      maxHp = 10,
      defense = 10,
      weight = 8,
      attack = 10
    )

    scheduler.addUnit(enemy)
    scheduler.addUnit(otherEnemy)

    scheduler.increaseActionBars(20.0)
    assertEquals(scheduler.nextUnit, Some(enemy))
  }

}
