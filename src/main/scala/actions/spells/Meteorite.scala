package cl.uchile.dcc
package actions.spells

import actions.{Action, Source, Target}

/**
 * Represents the meteorite spell action
 *
 * @param name the name of the action
 */
class Meteorite(val name: String) extends Action {
  override def execute(source: Source, target: Target): Boolean = {
    source.castMeteorite(target)
  }
}
