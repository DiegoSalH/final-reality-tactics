package cl.uchile.dcc
package actions

import items.potions.Potion
import scala.collection.mutable.ArrayBuffer

/**
 * Represents an action for consuming a potion
 *
 * That action stores the potions that may be used when performing it
 *
 * @param name the name of the action
 * @param items the potions available to this action
 */
class ConsumePotion(val name: String, val items: ArrayBuffer[Potion]) extends Action
