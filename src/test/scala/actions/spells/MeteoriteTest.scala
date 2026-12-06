package cl.uchile.dcc
package actions.spells

import items.weapons.Wand
import units.{BlackMage, Enemy}
import map.Panel
import actions.ConsumePotion
import items.potions.MagicStrengthPotion

import cl.uchile.dcc.exceptions.InsufficientManaException
import munit.FunSuite

class MeteoriteTest extends FunSuite {
  var meteorite: Meteorite = _
  var blackMage: BlackMage = _
  var wand: Wand = _

  override def beforeEach(context: BeforeEach): Unit = {
    meteorite = new Meteorite("Meteorite")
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

  test("A meteorite action has a name") {
    assertEquals(meteorite.name, "Meteorite")
  }

  test("A black mage can cast a meteorite on a panel") {
    val enemy1 = new Enemy(
      "Enemy 1",
      maxHp = 100,
      defense = 10,
      weight = 10,
      attack = 20
    )

    val enemy2 = new Enemy(
      "Enemy 2",
      maxHp = 100,
      defense = 10,
      weight = 10,
      attack = 20
    )

    val panel = new Panel(0,0)
    panel.addUnit(enemy1)
    panel.addUnit(enemy2)
    blackMage.equipWeapon(wand)
    blackMage.addAction(meteorite)

    val result = blackMage.doAction(meteorite, panel)

    assert(result)
    assertEquals(enemy1.hp, 80)
    assertEquals(enemy2.hp, 80)
    assertEquals(blackMage.mana, 50)
  }

  test("Magic strengh increases meteorite damage and is consumed") {
    val enemy1 = new Enemy(
      "Enemy 1",
      maxHp = 100,
      defense = 10,
      weight = 10,
      attack = 20
    )

    val enemy2 = new Enemy(
      "Enemy 2",
      maxHp = 100,
      defense = 10,
      weight = 10,
      attack = 20
    )

    val panel = new Panel(0,0)
    panel.addUnit(enemy1)
    panel.addUnit(enemy2)

    blackMage.equipWeapon(wand)
    val potion = new MagicStrengthPotion("Magic Strength Potion")
    val consume = new ConsumePotion("Consume potion", List(potion))
    blackMage.addItem(potion)
    blackMage.addAction(consume)
    blackMage.doAction(consume, potion)

    blackMage.addAction(meteorite)
    val result = blackMage.doAction(meteorite, panel)

    assert(result)
    assertEquals(enemy1.hp, 70)
    assertEquals(enemy2.hp, 70)
    assertEquals(blackMage.mana, 50)
    assert(!blackMage.magicStrengthActive)
  }

  test("A black mage cannot cast meteorite without enough mana") {
    val panel = new Panel(0, 0)
    blackMage.equipWand(wand)
    blackMage.spendMana(60)
    blackMage.addAction(meteorite)

    val exception = intercept[InsufficientManaException] {
      blackMage.doAction(meteorite, panel)
    }
    assertEquals(exception.getMessage, "Not enough mana to cast Meteorite")
    assertEquals(blackMage.mana, 40)
  }

  test("Meteorite does not affect defeated units on a panel") {
    val defeatedEnemy = new Enemy(
      "Defeated Enemy",
      maxHp = 100,
      defense = 10,
      weight = 10,
      attack = 20
    )

    val aliveEnemy = new Enemy(
      "Defeated Enemy",
      maxHp = 100,
      defense = 10,
      weight = 10,
      attack = 20
    )

    defeatedEnemy.receiveDamage(100)
    val panel = new Panel(0,0)
    panel.addUnit(aliveEnemy)
    panel.addUnit(defeatedEnemy)

    blackMage.equipWand(wand)
    blackMage.addAction(meteorite)
    val result = blackMage.doAction(meteorite, panel)

    assert(result)
    assertEquals(defeatedEnemy.hp, 0)
    assertEquals(aliveEnemy.hp, 80)
    assertEquals(blackMage.mana, 50)
  }

  test("Meteorite cannot target an individual unit") {
    val enemy = new Enemy("Enemy", 100, 10, 10, 20)

    blackMage.equipWeapon(wand)
    blackMage.addAction(meteorite)

    assert(!blackMage.doAction(meteorite, enemy))
    assertEquals(enemy.hp, 100)
    assertEquals(blackMage.mana, 100)
  }
}
