package cl.uchile.dcc
package actions

import items.potions.Potion

/**
 * Represents an action for consuming a potion.
 *
 * Stores the initially available potions and delegates inventory
 * validation and consumption to the source.
 *
 * @param name the name of the action
 * @param items the potions initially available to this action
 */
class ConsumePotion(val name: String, val items: List[Potion]) extends Action {

  /**
   * Attempts to consume the selected potion.
   *
   * Validates that the target is one of the available potion instances
   * before delegating the consumption operation to the source.
   *
   * @param source the entity attempting to consume the potion
   * @param target the selected potion
   * @return true if the potion is consumed successfully, false otherwise
   */
  override def execute(source: Source, target: Target): Boolean = {
    items.find(potion => potion eq target) match {
      case Some(potion) => source.consumePotion(potion)
      case None => false
    }
  }
}
