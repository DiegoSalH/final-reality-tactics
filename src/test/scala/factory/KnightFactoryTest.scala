package cl.uchile.dcc
package factory

import munit.FunSuite
import scala.util.Random

class KnightFactoryTest extends FunSuite {
  private var factory: CharacterFactory = _

  override def beforeEach(context: BeforeEach): Unit = {
    factory = new KnightFactory(new Random(42))
  }

  test("The factory creates a knight with valid attributes") {
    val knight = factory.createCharacter("Knight")

    assertEquals(knight.name, "Knight")
    assert(knight.maxHp >= 100 && knight.maxHp <= 150)
    assert(knight.defense >= 15 && knight.defense <= 30)
    assert(knight.weight >= 20 && knight.weight <= 35)
    assertEquals(knight.hp, knight.maxHp)
  }

  test("The factory creates a character with the provided name") {
    val knight = factory.createCharacter("Arthur")
    assertEquals(knight.name, "Arthur")
  }

  test("The factory creates independent character instances") {
    val knight1 = factory.createCharacter("Knight")
    val knight2 = factory.createCharacter("Knight")

    assert(!(knight1 eq knight2))
  }

  test("The factory creates a knight with an equipped weapon") {
    val knight = factory.createCharacter("Knight")
    assert(knight.weaponSlot.isDefined)
  }

  test("The equipped weapon belongs to the created knight") {
    val knight = factory.createCharacter("Knight")
    val weapon = knight.weaponSlot.get

    assertEquals(weapon.owner, Some(knight))
  }

  test("The equipped weapon is compatible with the knight") {
    val knight = factory.createCharacter("Knight")
    val weapon = knight.weaponSlot.get
    val compatibleNames = List("Sword", "Dagger", "Bow")

    assert(compatibleNames.contains(weapon.name))
  }

  test("The factory adds the equipped weapon to the inventory") {
    val knight = factory.createCharacter("Knight")
    val weapon = knight.weaponSlot.get

    assert(knight.inventory.contains(weapon))
  }

  test("The factory creates a knight with three initial items") {
    val knight = factory.createCharacter("Knight")
    assertEquals(knight.inventory.size, 3)
  }

  test("The factory creates two compatible potions") {
    val knight = factory.createCharacter("Knight")
    val weapon = knight.weaponSlot.get
    val potions = knight.inventory.filterNot(_ eq weapon)
    val compatibleNames = List(
      "Healing Potion",
      "Fortress Potion"
    )

    assertEquals(potions.size, 2)
    assert(potions.forall(potion => compatibleNames.contains(potion.name)))
  }

  test("The factory creates a knight with four available actions") {
    val knight = factory.createCharacter("Knight")

    assertEquals(knight.actions.size, 4)
  }

  test("The created knight has all its corresponding actions") {
    val knight = factory.createCharacter("Knight")

    assert(knight.findAction("Attack").isDefined)
    assert(knight.findAction("Move").isDefined)
    assert(knight.findAction("Equip Weapon").isDefined)
    assert(knight.findAction("Consume Potion").isDefined)
  }
}
