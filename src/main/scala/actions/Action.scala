package cl.uchile.dcc
package actions

/**
 * Represents an action that can be performed in the game
 */
trait Action {

  /** Returns the name of this action */
  def name: String

  def execute(source: Source, target: Target): Boolean = false
}
