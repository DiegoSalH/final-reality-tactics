package cl.uchile.dcc
package actions

/**
 * Represents a movement action in the game
 *
 * @param name the name of the action
 */
class Move(val name: String) extends Action {
  
  override def execute(source: Source, target: Target): Boolean = {
    source.move(target)
  }
}
