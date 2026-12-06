package cl.uchile.dcc
package actions.spells

import units.{BlackMage, Enemy}
import items.weapons.{Dagger, Wand}
import actions.ConsumePotion
import items.potions.MagicStrengthPotion

import cl.uchile.dcc.exceptions.{InsufficientManaException, InvalidWeaponException}
import munit.FunSuite

class ThunderTest extends FunSuite{
  var thunder: Thunder = _
  var blackMage: BlackMage = _
  var wand: Wand = _

  override def beforeEach(context: BeforeEach): Unit = {
    thunder = new Thunder("Thunder strike")
    blackMage = new BlackMage(
      "Black Mage",
      maxHp = 60,
      defense = 10,
      weight = 5,
      maxMana = 100
    )
    wand = new Wand(
      "Wand",
      damage = 5,
      weight = 2,
      owner = None,
      magicDamage = 20
    )
  }

  test("A thunder action has a name") {
    assertEquals(thunder.name, "Thunder strike")
  }

  test("A black mage can cast thunder with a magical weapon") {
    val enemy = new Enemy(
      "Enemy",
      maxHp = 100,
      defense = 10,
      weight = 10,
      attack = 20
    )
    blackMage.equipWand(wand)

    blackMage.addAction(thunder)

    assertEquals(blackMage.weaponSlot, Some(wand))
    assertEquals(blackMage.mana, 100)

    val result = blackMage.doAction(thunder, enemy)

    assert(result)
    assertEquals(enemy.hp, 80)
    assertEquals(blackMage.mana, 80)
  }

  test("Magic strength increases thunder damage and is consumed"){
    val enemy = new Enemy(
      "Enemy",
      maxHp = 100,
      defense = 10,
      weight = 10,
      attack = 20
    )
    blackMage.equipWand(wand)
    val potion = new MagicStrengthPotion("Magic Strength Potion")
    val consume = new ConsumePotion("Consume potion", List(potion))
    blackMage.addItem(potion)
    blackMage.addAction(consume)
    blackMage.doAction(consume, potion)

    assert(blackMage.magicStrengthActive)
    blackMage.addAction(thunder)

    val result = blackMage.doAction(thunder, enemy)

    assert(result)
    assertEquals(enemy.hp, 70)
    assertEquals(blackMage.mana, 80)
    assert(!blackMage.magicStrengthActive)
  }

  test("A black mage cannot cast thunder without enough mana") {
    val enemy = new Enemy(
      "Enemy",
      maxHp = 100,
      defense = 10,
      weight = 10,
      attack = 20
    )

    blackMage.equipWeapon(wand)
    blackMage.spendMana(90)
    blackMage.addAction(thunder)

    val exception = intercept[InsufficientManaException] {
      blackMage.doAction(thunder, enemy)
    }

    assertEquals(exception.getMessage, "Not enough mana to cast Thunder")
    assertEquals(blackMage.mana, 10)
    assertEquals(enemy.hp, 100)

  }

  test("A black mage cannot cast thunder with a non-magical weapon") {
    val enemy = new Enemy(
      "Enemy",
      maxHp = 100,
      defense = 10,
      weight = 10,
      attack = 20
    )
    val dagger = Dagger(
      "Dagger",
      damage = 10,
      weight = 3,
      owner = None
    )

    blackMage.equipWeapon(dagger)
    blackMage.addAction(thunder)

    val exception = intercept[InvalidWeaponException] {
      blackMage.doAction(thunder, enemy)
    }

    assertEquals(exception.getMessage, "A magical character must have a magical weapon to cast spells")
    assertEquals(enemy.hp, 100)
    assertEquals(blackMage.mana, 100)
  }

}
