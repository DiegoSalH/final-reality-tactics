package cl.uchile.dcc
package actions.spells

import actions.{Action, Source, Target}

/**
 * Represents the meteorite spell action
 *
 * @param name the name of the action
 */
class Meteorite(val name: String) extends Action {

  /**
   * Executes the Meteorite spell by delegating its casting to the source.
   *
   * @param source the entity casting the spell
   * @param target the target panel receiving the spell
   * @return true if the spell succeeds, false otherwise
   */
  override def execute(source: Source, target: Target): Boolean = {
    source.castMeteorite(target)
  }
}
