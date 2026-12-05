package cl.uchile.dcc
package factory

import munit.FunSuite
import units.{Enemy, Knight}
import scala.util.Random

class WhiteMageFactoryTest extends FunSuite {
  private var factory: CharacterFactory = _

  override def beforeEach(context: BeforeEach): Unit = {
    factory = new WhiteMageFactory(new Random(42))
  }

  test("The factory creates a white mage with valid attributes") {
    val mage = factory.createCharacter("White Mage")

    assertEquals(mage.name, "White Mage")
    assert(mage.maxHp >= 70 && mage.maxHp <= 110)
    assert(mage.defense >= 10 && mage.defense <= 20)
    assert(mage.weight >= 10 && mage.weight <= 20)
    assertEquals(mage.hp, mage.maxHp)
  }

  test("The factory creates a character with the provided name"){
    val mage = factory.createCharacter("Gandalf")
    assertEquals(mage.name, "Gandalf")
  }

  test("The factory creates independent character instances") {
    val mage1 = factory.createCharacter("White Mage")
    val mage2 = factory.createCharacter("White Mage")

    assert(!(mage1 eq mage2))
  }

  test("The factory creates a white mage with a magical weapon"){
    for (_ <- 1 to 30) {
      val mage = factory.createCharacter("White Mage")

      assert(mage.weaponSlot.isDefined)

      val weapon = mage.weaponSlot.get
      val compatibleNames = List("Wand", "Staff")
      assert(compatibleNames.contains(weapon.name))
      assert(weapon.magicDamageOption.isDefined)
      assertEquals(weapon.owner, Some(mage))
      assert(mage.inventory.contains(weapon))
    }
  }

  test("The factory creates a white mage with tw compatible potions") {
    for (_ <- 1 to 30) {
      val mage = factory.createCharacter("White Mage")
      val weapon = mage.weaponSlot.get
      val potions = mage.inventory.filterNot(_ eq weapon)
      val compatibleNames = List(
        "Healing Potion",
        "Fortress Potion",
        "Mana Potion",
        "Magic Strength Potion"
      )

      assertEquals(mage.inventory.size, 3)
      assertEquals(potions.size, 2)
      assert(potions.forall(potion =>
        compatibleNames.contains(potion.name)
      ))
    }
  }

  test("The created white mage has all its corresponding actions") {
    val mage = factory.createCharacter("White Mage")
    assertEquals(mage.actions.size, 6)

    assert(mage.findAction("Attack").isDefined)
    assert(mage.findAction("Move").isDefined)
    assert(mage.findAction("Equip Weapon").isDefined)
    assert(mage.findAction("Consume Potion").isDefined)
    assert(mage.findAction("Heal").isDefined)
    assert(mage.findAction("Purify").isDefined)
  }

  test("The created white mage can cast Heal") {
    val mage = factory.createCharacter("White Mage")
    val knight = new Knight("Knight", 100, 20, 20)
    knight.receiveDamage(50)
    val heal = mage.findAction("Heal").get

    assert(mage.doAction(heal, knight))
    assert(knight.hp > 50)
  }

  test("The created white mage can cast Purify") {
    val mage = factory.createCharacter("White Mage")
    val enemy = new Enemy("Enemy", 200, 10, 10, 20)
    val purify = mage.findAction("Purify").get

    assert(mage.doAction(purify, enemy))
    assert(enemy.hp < 200)
  }
}
