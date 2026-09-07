package cl.uchile.dcc
package actions

import items.weapons.Weapon
import scala.collection.mutable.ArrayBuffer

class EquipWeapon(val name: String, val items: ArrayBuffer[Weapon]) extends Action
