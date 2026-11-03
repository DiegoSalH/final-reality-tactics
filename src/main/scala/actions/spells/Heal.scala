package cl.uchile.dcc
package actions.spells

import actions.{Action, Source, Target}

/**
 * Represents the heal spell action
 *
 * @param name the name of the action
 */
class Heal(val name: String) extends Action {
  override def execute(source: Source, target: Target): Boolean = {
    source.castHeal(target)
  }
}
