package cl.uchile.dcc
package units

abstract class AbstractMagicUser(name: String, hp: Int, defense: Int, weight: Int, val mana: Int) extends AbstractCharacter(name, hp, defense, weight) with MagicUser
