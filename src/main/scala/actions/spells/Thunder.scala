package cl.uchile.dcc
package actions.spells

import actions.{Action, Source, Target}

/**
 * Represents the thunder spell action
 *
 * @param name the name of the action
 */
class Thunder(val name: String) extends Action {
  override def execute(source: Source, target: Target): Boolean = {
    source.castThunder(target)
  }
}
