package cl.uchile.dcc
package units

import actions.Target

/**
 * Represents an enemy unit in the game
 *
 * Unlike characters, an enemy has its own attack points and does not use
 * weapons or an inventory
 *
 * @param name the name of the enemy
 * @param maxHp the maximum health points of the enemy
 * @param defense the initial defense of the enemy
 * @param weight the weight of the enemy
 * @param attack the attack points of the enemy
 */
class Enemy(name: String, maxHp: Int, defense: Int, weight: Int, val attack: Int) extends AbstractUnit(name, maxHp, defense, weight) {

  /**
   * Attacks the given target using the enemy's own attack points.
   *
   * @param target the target of the attack
   * @return true if the attack succeeds, false otherwise
   */
  override def attack(target: Target): Boolean = {
    target.receiveAttack(this.attack)
  }

  /**
   * Receives the Purify spell, losing 15 percent of its current
   * health points plus half the incoming magical damage.
   *
   * @param magicDamage the incoming magical damage
   * @return true if the spell is received successfully
   * @throws exceptions.DefeatedTargetException if this enemy is defeated
   */
  override def receivePurify(magicDamage: Int): Boolean = {
    validateCanReceiveAction()
    val damage = (hp*0.15).toInt + magicDamage / 2
    receiveDamage(damage)
    true
  }
}
