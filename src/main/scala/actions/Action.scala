package cl.uchile.dcc
package actions

/**
 * Represents an action that can be performed in the game
 */
trait Action {

  /** Returns the name of this action */
  def name: String

  /**
   * Executes this action using the given source and target.
   *
   * @param source the entity performing the action
   * @param target the entity receiving the action
   * @return true if the action was successfully performed, false otherwise
   */
  def execute(source: Source, target: Target): Boolean = false

  /** Returns whether this action requires a target from the opposing team. */
  def requiresEnemyTarget: Boolean = false
}
