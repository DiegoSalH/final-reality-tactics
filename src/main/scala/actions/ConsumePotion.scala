package cl.uchile.dcc
package actions

import items.potions.Potion
import scala.collection.mutable.ArrayBuffer

class ConsumePotion(val name: String, val items: ArrayBuffer[Potion]) extends Action
