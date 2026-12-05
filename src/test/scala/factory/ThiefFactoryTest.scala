package cl.uchile.dcc
package factory

import munit.FunSuite
import scala.util.Random

class ThiefFactoryTest extends FunSuite {
  private var factory: CharacterFactory = _

  override def beforeEach(context: BeforeEach): Unit = {
    factory = new ThiefFactory(new Random(42))
  }

  test("The factory creates a thief with valid attributes") {
    val thief = factory.createCharacter("Thief")

    assertEquals(thief.name, "Thief")
    assert(thief.maxHp >= 70 && thief.maxHp <= 100)
    assert(thief.defense >= 5 && thief.defense <= 15)
    assert(thief.weight >= 10 && thief.weight <= 20)
    assertEquals(thief.hp, thief.maxHp)
  }

  test("The factory creates a character with the provided name") {
    val thief = factory.createCharacter("Ladronzuelo xd")

    assertEquals(thief.name, "Ladronzuelo xd")
  }

  test("The factory creates independent character instances") {
    val thief1 = factory.createCharacter("Thief")
    val thief2 = factory.createCharacter("Thief")

    assert(!(thief1 eq thief2))
  }

  test("The factory creates a thief with a compatible weapon") {
    for (_ <- 1 to 30) {
      val thief = factory.createCharacter("Thief")

      assert(thief.weaponSlot.isDefined)

      val weapon = thief.weaponSlot.get
      val compatibleNames = List("Sword", "Dagger")

      assert(compatibleNames.contains(weapon.name))
      assertEquals(weapon.owner, Some(thief))
      assert(thief.inventory.contains(weapon))
    }
  }

  test("The factory creates a thief with two compatible potions") {
    for (_ <- 1 to 30) {
      val thief = factory.createCharacter("Thief")
      val weapon = thief.weaponSlot.get
      val potions = thief.inventory.filterNot(_ eq weapon)

      val compatibleNames = List(
        "Healing Potion",
        "Fortress Potion"
      )

      assertEquals(thief.inventory.size, 3)
      assertEquals(potions.size, 2)
      assert(potions.forall(potion =>
        compatibleNames.contains(potion.name)
      ))
    }
  }

  test("The created thief has all its corresponding actions") {
    val thief = factory.createCharacter("Thief")

    assertEquals(thief.actions.size, 4)

    assert(thief.findAction("Attack").isDefined)
    assert(thief.findAction("Move").isDefined)
    assert(thief.findAction("Equip Weapon").isDefined)
    assert(thief.findAction("Consume Potion").isDefined)
  }
}
