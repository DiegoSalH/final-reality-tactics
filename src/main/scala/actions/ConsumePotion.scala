package cl.uchile.dcc
package actions

import items.potions.Potion

/**
 * Represents an action for consuming a potion
 *
 * That action stores the potions that may be used when performing it
 *
 * @param name the name of the action
 * @param items the potions available to this action
 */
class ConsumePotion(val name: String, val items: List[Potion]) extends Action {
  override def execute(source: Source, target: Target): Boolean = {
    target.receiveConsume(source)
  }
}
