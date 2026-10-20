package cl.uchile.dcc
package actions

/**
 * Represents an attack action in the game
 *
 * @param name the name of the action
 */
class Attack(val name: String) extends Action {

  override def execute(source: Source, target: Target): Boolean = {
    target.receiveAttack(source, this)
  }
}
