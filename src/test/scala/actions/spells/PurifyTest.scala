package cl.uchile.dcc
package actions.spells

import items.weapons.Staff
import units.{Enemy, Knight, WhiteMage}
import actions.ConsumePotion
import items.potions.MagicStrengthPotion

import cl.uchile.dcc.exceptions.{InsufficientManaException, InvalidTargetException}
import munit.FunSuite

class PurifyTest extends FunSuite {
  var purify: Purify = _
  var whiteMage: WhiteMage = _
  var staff: Staff = _

  override def beforeEach(context: BeforeEach): Unit = {
    purify = new Purify("Purify")
    whiteMage = new WhiteMage(
      "White Mage",
      maxHp = 60,
      defense = 10,
      weight = 5,
      maxMana = 100
    )
    staff = new Staff(
      "Staff",
      damage = 5,
      weight = 5,
      owner = None,
      magicDamage = 20
    )
  }

  test("A purify action has a name") {
    assertEquals(purify.name, "Purify")
  }

  test("A white mage can cast purify on an enemy") {
    val enemy = new Enemy(
      "Enemy",
      maxHp = 100,
      defense = 10,
      weight = 10,
      attack = 20
    )
    enemy.receiveDamage(20)
    whiteMage.equipWeapon(staff)
    whiteMage.addAction(purify)

    val result = whiteMage.doAction(purify, enemy)
    assert(result)
    assertEquals(enemy.hp, 58)
    assertEquals(whiteMage.mana, 75)
  }

  test("Magic strength increases purify damage and is consumed") {
    val enemy = new Enemy(
      "Enemy",
      maxHp = 100,
      defense = 10,
      weight = 10,
      attack = 20
    )
    enemy.receiveDamage(20)
    whiteMage.equipStaff(staff)

    val potion = new MagicStrengthPotion("Magic Strength Potion")
    val consume = new ConsumePotion("Consume potion", List(potion))
    whiteMage.addItem(potion)
    whiteMage.addAction(consume)
    whiteMage.doAction(consume, potion)
    assert(whiteMage.magicStrengthActive)
    whiteMage.addAction(purify)
    val result = whiteMage.doAction(purify, enemy)

    assert(result)
    assertEquals(enemy.hp, 53)
    assertEquals(whiteMage.mana, 75)
    assert(!whiteMage.magicStrengthActive)
  }

  test("A white mage cannot cast purify on a character"){
    val knight = new Knight(
      "Knight",
      maxHp = 100,
      defense = 20,
      weight = 10
    )
    whiteMage.equipWeapon(staff)
    whiteMage.addAction(purify)

    val exception = intercept[InvalidTargetException] {
      whiteMage.doAction(purify, knight)
    }

    assertEquals(exception.getMessage, "Purify can only target enemies")
    assertEquals(knight.hp, 100)
    assertEquals(whiteMage.mana, 100)
  }

  test("A white mage cannot cast purify without enough mana") {
    val enemy = new Enemy(
      "Enemy",
      maxHp = 100,
      defense = 10,
      weight = 10,
      attack = 20
    )
    whiteMage.equipWeapon(staff)
    whiteMage.spendMana(80)
    whiteMage.addAction(purify)

    val exception = intercept[InsufficientManaException] {
      whiteMage.doAction(purify, enemy)
    }

    assertEquals(exception.getMessage, "Not enough mana to cast Purify")
    assertEquals(whiteMage.mana, 20)
    assertEquals(enemy.hp, 100)

  }
}