package cl.uchile.dcc
package units

class Enemy(name: String,
            hp: Int,
            defense: Int,
            weight: Int,
            val attack: Int) extends AbstractUnit(name, hp, defense, weight)
