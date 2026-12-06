package cl.uchile.dcc
package actions

/**
 * Represents an attack action in the game
 *
 * @param name the name of the action
 */
class Attack(val name: String) extends Action {

  /**
   * Executes an attack by delegating the operation to the source.
   *
   * @param source the entity performing the attack
   * @param target the entity receiving the attack
   * @return true if the attack succeeds, false otherwise
   */
  override def execute(source: Source, target: Target): Boolean = {
    source.attack(target)
  }

  /** Returns true because attacks must target opposing units. */
  override def requiresEnemyTarget: Boolean = true
}
