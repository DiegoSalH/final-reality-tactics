package cl.uchile.dcc
package items.weapons

/**
 * Represents a magical weapon with additional magical damage
 */
trait MagicWeapon extends Weapon{

  /** Returns the magical damage points of this weapon */
  def magicDamage: Int

  /**
   * Returns the magical damage provided by this weapon.
   *
   * @return Some containing the magical damage points
   */
  override def magicDamageOption: Option[Int] = Some(magicDamage)
}
