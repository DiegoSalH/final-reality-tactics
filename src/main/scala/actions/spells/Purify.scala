package cl.uchile.dcc
package actions.spells

import actions.{Action, Source, Target}

/**
 * Represents the purify spell action
 *
 * @param name the name of the action
 */
class Purify(val name: String) extends Action {
  override def execute(source: Source, target: Target): Boolean = {
    source.castPurify(target)
  }
}
