package cl.uchile.dcc
package units

abstract class AbstractUnit(val name: String,
                            val maxHp: Int,
                            private var _defense: Int,
                            val weight: Int) extends GameUnit {
  private var _hp: Int = maxHp

  def hp: Int = _hp

  def receiveDamage(amount: Int): Unit = {
    if (amount >= 0) {
      if (_hp - amount < 0) {
        _hp = 0
      } else {
        _hp -= amount
      }
    }
  }

  def heal(amount: Int): Unit = {
    if (amount >= 0) {
      if (_hp + amount > maxHp) {
        _hp = maxHp
      } else {
        _hp += amount
      }
    }
  }

  def defense: Int = _defense
  // El setter de defensa es un poco complicado, porque no existe algo como una "defensa maxima" asi como con la vida (lo vere despues)

  }

}
