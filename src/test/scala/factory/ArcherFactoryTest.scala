package cl.uchile.dcc
package factory

import munit.FunSuite
import scala.util.Random

class ArcherFactoryTest extends FunSuite {
  private var factory: CharacterFactory = _

  override def beforeEach(context: BeforeEach): Unit = {
    factory = new ArcherFactory(new Random(42))
  }

  test("The factory creates an archer with valid attributes") {
    val archer = factory.createCharacter("Archer")

    assertEquals(archer.name, "Archer")
    assert(archer.maxHp >= 80 && archer.maxHp <= 120)
    assert(archer.defense >= 10 && archer.defense <= 20)
    assert(archer.weight >= 15 && archer.weight <= 25)
    assertEquals(archer.hp, archer.maxHp)
  }

  test("The factory creates a character with the provided name") {
    val archer = factory.createCharacter("Robin")
    assertEquals(archer.name, "Robin")
  }

  test("The factory creates independent character instances") {
    val archer1 = factory.createCharacter("Archer")
    val archer2 = factory.createCharacter("Archer")

    assert(!(archer1 eq archer2))
  }
  
  test("The factory creates an archer with a compatible weapon") {
    for (_ <- 1 to 30) {
      val archer = factory.createCharacter("Archer")

      assert(archer.weaponSlot.isDefined)

      val weapon = archer.weaponSlot.get
      val compatibleNames = List("Sword", "Bow", "Wand")

      assert(compatibleNames.contains(weapon.name))
      assertEquals(weapon.owner, Some(archer))
      assert(archer.inventory.contains(weapon))
    }
  }
  
  test("The factory creates an archer with two compatible potions") {
    for (_ <- 1 to 30) {
      val archer = factory.createCharacter("Archer")
      val weapon = archer.weaponSlot.get
      val potions = archer.inventory.filterNot(_ eq weapon)

      val compatibleNames = List(
        "Healing Potion",
        "Fortress Potion"
      )

      assertEquals(archer.inventory.size, 3)
      assertEquals(potions.size, 2)
      assert(potions.forall(potion =>
        compatibleNames.contains(potion.name)
      ))
    }
  }

  test("The created archer has all its corresponding actions") {
    val archer = factory.createCharacter("Archer")

    assertEquals(archer.actions.size, 4)

    assert(archer.findAction("Attack").isDefined)
    assert(archer.findAction("Move").isDefined)
    assert(archer.findAction("Equip Weapon").isDefined)
    assert(archer.findAction("Consume Potion").isDefined)
  }
  
}

