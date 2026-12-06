package cl.uchile.dcc
package actions.spells

import actions.{Action, Source, Target}

/**
 * Represents the purify spell action
 *
 * @param name the name of the action
 */
class Purify(val name: String) extends Action {

  /**
   * Executes the Purify spell by delegating its casting to the source.
   *
   * @param source the entity casting the spell
   * @param target the enemy receiving the spell
   * @return true if the spell succeeds, false otherwise
   */
  override def execute(source: Source, target: Target): Boolean = {
    source.castPurify(target)
  }
}
