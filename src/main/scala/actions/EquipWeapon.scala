package cl.uchile.dcc
package actions

import items.weapons.Weapon
import scala.collection.mutable.ArrayBuffer

/**
 * Represents an action for equipping a weapon
 *
 * The action stores the weapons that may be used when performing it
 *
 * @param name the name of the action
 * @param items the weapons available to this action
 */
class EquipWeapon(val name: String, val items: ArrayBuffer[Weapon]) extends Action
