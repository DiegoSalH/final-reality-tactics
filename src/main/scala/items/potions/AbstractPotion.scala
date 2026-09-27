package cl.uchile.dcc
package items.potions

import items.AbstractItem

/**
 * Base class for all potions in the game
 *
 * @param name the name of the potion
 */
abstract class AbstractPotion(name: String) extends AbstractItem(name) with Potion

