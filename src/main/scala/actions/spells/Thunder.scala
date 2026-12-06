package cl.uchile.dcc
package actions.spells

import actions.{Action, Source, Target}

/**
 * Represents the thunder spell action
 *
 * @param name the name of the action
 */
class Thunder(val name: String) extends Action {

  /**
   * Executes the Thunder spell by delegating its casting to the source.
   *
   * @param source the entity casting the spell
   * @param target the target receiving the spell
   * @return true if the spell succeeds, false otherwise
   */
  override def execute(source: Source, target: Target): Boolean = {
    source.castThunder(target)
  }
}
