package cl.uchile.dcc
package actions

/**
 * Represents a movement action in the game
 *
 * @param name the name of the action
 */
class Move(val name: String) extends Action {

  /**
   * Executes a movement action by delegating the operation to the source.
   *
   * @param source the unit attempting to move
   * @param target the destination of the movement
   * @return true if the movement succeeds, false otherwise
   */
  override def execute(source: Source, target: Target): Boolean = {
    source.move(target)
  }
}
