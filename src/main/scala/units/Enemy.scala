package cl.uchile.dcc
package units

class Enemy(name: String,
            maxHp: Int,
            defense: Int,
            weight: Int,
            val attack: Int) extends AbstractUnit(name, maxHp, defense, weight)
