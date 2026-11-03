package cl.uchile.dcc
package actions

import map.Panel
import exceptions.InvalidMovementException
import units.Knight
import munit.FunSuite

class MoveTest extends FunSuite {
  var moveAction: Move = _

  override def beforeEach(context: BeforeEach): Unit = {
    moveAction = new Move("Move to Panel X")
  }

  test("A move action has a name") {
    assertEquals(moveAction.name, "Move to Panel X")
  }

  test("A unit can move to an adjacent panel") {
    val origin = new Panel(0, 0)
    val destination = new Panel(1, 0)

    origin.addNeighbor(destination)

    val knight = new Knight(
      "Knight",
      maxHp = 100,
      defense = 20,
      weight = 10
    )

    origin.addUnit(knight)

    knight.setCurrentPanel(Some(origin))

    val move = new Move("Move")

    knight.addAction(move)

    val result = knight.doAction(move, destination)

    assert(result)
    assert(!origin.units.contains(knight))
    assert(destination.units.contains(knight))
    assertEquals(knight.currentPanel, Some(destination))
  }

  test("A unit cannot move to a non-adjacent panel") {
    val origin = new Panel(0, 0)
    val destination = new Panel(3, 0)

    val knight = new Knight(
      "Knight",
      maxHp = 100,
      defense = 20,
      weight = 10
    )

    origin.addUnit(knight)
    knight.setCurrentPanel(Some(origin))

    val move = new Move("Move")
    knight.addAction(move)

    val exception = intercept[InvalidMovementException] {
      knight.doAction(move, destination)
    }

    assertEquals(exception.getMessage, "Unit can only move to an adjacent panel")
    assert(origin.units.contains(knight))
    assert(!destination.units.contains(knight))
    assertEquals(knight.currentPanel, Some(origin))
  }
}
