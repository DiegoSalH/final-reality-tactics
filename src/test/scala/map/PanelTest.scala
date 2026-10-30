package cl.uchile.dcc
package map

import units.Enemy

import munit.FunSuite

import scala.collection.mutable.ArrayBuffer

class PanelTest extends FunSuite{
  var panel: Panel = _
  var neighborsList: ArrayBuffer[Panel] = _

  override def beforeEach(context: BeforeEach): Unit = {
    neighborsList = ArrayBuffer[Panel]()
    panel = new Panel(3,4)
  }

  test("A panel has x and y coordinates") {
    assertEquals(panel.x, 3)
    assertEquals(panel.y, 4)
  }

  test("A panel has a list of units") {
    assert(panel.units.isEmpty)
  }

  test("A panel has a list of adjacent panels") {
    assert(panel.neighbors.isEmpty)
  }

  test("A panel can add a unit") {
    val enemy = new Enemy(
      "Enemy",
      maxHp = 100,
      defense = 10,
      weight = 10,
      attack = 20
    )

    panel.addUnit(enemy)
    assertEquals(panel.units, List(enemy))
  }

  test("Adjacent panels become neighbors") {
    val otherPanel = new Panel(4,4)
    panel.addNeighbor(otherPanel)
    assert(panel.neighbors.contains(otherPanel))
    assert(otherPanel.neighbors.contains(panel))
  }

  test("Non adjacent panels aren't added as neighbors") {
    val otherPanel = new Panel(10,10)
    panel.addNeighbor(otherPanel)
    assert(!panel.neighbors.contains(otherPanel))
  }

  test("A neighbor is not added twice") {
    val otherPanel = new Panel(4,4)
    panel.addNeighbor(otherPanel)
    panel.addNeighbor(otherPanel)
    assertEquals(panel.neighbors.count(_==otherPanel), 1)
  }

  test("A panel can remove a unit") {
    val enemy = new Enemy(
      "Enemy",
      maxHp = 100,
      defense = 10,
      weight = 10,
      attack = 20
    )

    panel.addUnit(enemy)
    panel.removeUnit(enemy)

    assert(!panel.units.contains(enemy))
  }
  
}
