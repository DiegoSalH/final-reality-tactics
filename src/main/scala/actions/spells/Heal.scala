package cl.uchile.dcc
package actions.spells

import actions.{Action, Source, Target}

/**
 * Represents the heal spell action
 *
 * @param name the name of the action
 */
class Heal(val name: String) extends Action {

  /**
   * Executes the Heal spell by delegating its casting to the source.
   *
   * @param source the entity casting the spell
   * @param target the character receiving the healing effect
   * @return true if the spell succeeds, false otherwise
   */
  override def execute(source: Source, target: Target): Boolean = {
    source.castHeal(target)
  }
}
