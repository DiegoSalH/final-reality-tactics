package cl.uchile.dcc
package units

abstract class AbstractUnit(val name: String,
                            val hp: Int,
                            val defense: Int,
                            val weight: Int) extends GameUnit
