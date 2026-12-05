package cl.uchile.dcc
package factory

import munit.FunSuite
import units.Enemy
import map.Panel
import scala.util.Random

class BlackMageFactoryTest extends FunSuite {
  private var factory: CharacterFactory = _

  override def beforeEach(context: BeforeEach): Unit = {
    factory = new BlackMageFactory(new Random(42))
  }

  test("The factory creates a black mage with valid attributes") {
    val mage = factory.createCharacter("Black Mage")
    assertEquals(mage.name, "Black Mage")
    assert(mage.maxHp >= 60 && mage.maxHp <= 100)
    assert(mage.defense >= 5 && mage.defense <= 15)
    assert(mage.weight >= 10 && mage.weight <= 20)
    assertEquals(mage.hp, mage.maxHp)
  }

  test("The factory creates a character with the provided name") {
    val mage = factory.createCharacter("Merlin")
    assertEquals(mage.name, "Merlin")
  }

  test("The factory creates independent character instances") {
    val mage1 = factory.createCharacter("Black Mage")
    val mage2 = factory.createCharacter("Black Mage")
    assert(!(mage1 eq mage2))
  }

  test("The factory creates a black mage with a magical weapon") {
    for (_ <- 1 to 30) {
      val mage = factory.createCharacter("Black Mage")
      assert(mage.weaponSlot.isDefined)

      val weapon = mage.weaponSlot.get
      val compatibleNames = List("Wand", "Staff")

      assert(compatibleNames.contains(weapon.name))
      assert(weapon.magicDamageOption.isDefined)
      assertEquals(weapon.owner, Some(mage))
      assert(mage.inventory.contains(weapon))
    }
  }

  test("The factory creates a black mage with two compatible potions") {
    for (_ <- 1 to 30) {
      val mage = factory.createCharacter("Black Mage")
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

  test("The created black mage has all its corresponding actions") {
    val mage = factory.createCharacter("Black Mage")

    assertEquals(mage.actions.size, 6)
    assert(mage.findAction("Attack").isDefined)
    assert(mage.findAction("Move").isDefined)
    assert(mage.findAction("Equip Weapon").isDefined)
    assert(mage.findAction("Consume Potion").isDefined)
    assert(mage.findAction("Thunder").isDefined)
    assert(mage.findAction("Meteorite").isDefined)
  }

  test("The created black mage can cast Thunder") {
    val mage = factory.createCharacter("Black Mage")
    val enemy = new Enemy("Enemy", 200, 10, 10, 20)
    val thunder = mage.findAction("Thunder").get

    assert(mage.doAction(thunder, enemy))
    assert(enemy.hp < 200)
  }

  test("The created black mage can cast Meteorite") {
    val mage = factory.createCharacter("Black Mage")
    val enemy = new Enemy("Enemy", 200, 10, 10, 20)
    val panel = new Panel(0, 0)
    panel.addUnit(enemy)
    enemy.setCurrentPanel(Some(panel))
    val meteorite = mage.findAction("Meteorite").get

    assert(mage.doAction(meteorite, panel))
    assert(enemy.hp < 200)
  }
}
