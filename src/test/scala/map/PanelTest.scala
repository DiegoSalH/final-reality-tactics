package cl.uchile.dcc
package map

import units.GameUnit
import munit.FunSuite
import scala.collection.mutable.ArrayBuffer

class PanelTest extends FunSuite{
  var panel: Panel = _
  var unitsList: ArrayBuffer[GameUnit] = _
  var neighborsList: ArrayBuffer[Panel] = _

  override def beforeEach(context: BeforeEach): Unit = {
    unitsList = ArrayBuffer[GameUnit]()
    neighborsList = ArrayBuffer[Panel]()
    panel = new Panel(3,4)
  }

  test("A panel has x and y coordinates") {
    assertEquals(panel.x, 3)
    assertEquals(panel.y, 4)
  }

  test("A panel has a list of units") {
    assertEquals(panel.units, unitsList)

    //Idea para despues: crear algo como una implementacion para añadir una unidad a un panel y testar que efectivamente
    // se añada al panel
  }

  test("A panel has a list of adjacent panels") {
    assertEquals(panel.neighbors, neighborsList)

    //Idea para despues: Crear implementacion que me deje recorrer de vecino en vecino, algo asi como
    // listas indexadas quizas, para poder revisar si una unidad puede llegar de A a B
    // de momento voy a dejar una lista que deberia contener los vecinos "en teoria"
  }
}
