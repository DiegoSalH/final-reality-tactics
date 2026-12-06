package cl.uchile.dcc
package actions

import munit.FunSuite
import items.potions.{FortressPotion, HealingPotion, MagicStrengthPotion, ManaPotion, Potion}
import units.{BlackMage, Knight}


class ConsumePotionTest extends FunSuite {
  var consumeAction: ConsumePotion = _
  var itemsList: List[Potion] = _
  var knight: Knight = _
  var blackMage: BlackMage = _

  override def beforeEach(context: BeforeEach): Unit = {
    itemsList = List[Potion]()
    consumeAction = new ConsumePotion("Drink health potion", itemsList)
    knight = new Knight(
      "Knight",
      maxHp = 100,
      defense = 20,
      weight = 10
    )
    blackMage = new BlackMage(
      "Black Mage",
      maxHp = 60,
      defense = 10,
      weight = 5,
      maxMana = 100
    )
  }

  test("A consume potion action has a name and an item list") {
    assertEquals(consumeAction.name, "Drink health potion")
    assertEquals(consumeAction.items, itemsList)
  }

  test("A knight can consume a healing potion") {
    val potion = new HealingPotion("Healing Potion")
    val consume = new ConsumePotion("Consume potion", List(potion))
    knight.addItem(potion)
    knight.addAction(consume)
    val result = knight.doAction(consume, potion)
    assert(result)
  }

  test("A knight cannot consume a mana potion") {
    val potion = new ManaPotion("Mana Potion")
    val consume = new ConsumePotion("Consume potion", List(potion))
    knight.addItem(potion)
    knight.addAction(consume)
    val result = knight.doAction(consume, potion)
    assert(!result)
  }

  test("A black mage can consume a mana potion") {
    blackMage.spendMana(50)

    val potion = new ManaPotion("Mana Potion")
    val consume = new ConsumePotion("Consume potion", List(potion))
    blackMage.addItem(potion)
    blackMage.addAction(consume)
    val result = blackMage.doAction(consume, potion)
    assert(result)
    assertEquals(blackMage.mana, 80)
  }

  test("A knight can use a healing potion") {
    knight.receiveDamage(50)
    val potion = new HealingPotion("Healing Potion")
    val consume = new ConsumePotion("Consume potion", List(potion))
    knight.addItem(potion)
    knight.addAction(consume)
    val result = knight.doAction(consume, potion)
    assert(result)
    assertEquals(knight.hp, 70)
  }

  test("A knight can use a fortress potion") {
    val potion = new FortressPotion("Fortress Potion")
    val consume = new ConsumePotion("Consume Potion", List(potion))
    knight.addItem(potion)
    knight.addAction(consume)
    val result = knight.doAction(consume, potion)

    assert(result)
    assertEquals(knight.defense, 23)
  }

  test("A black mage can use a magic strength potion") {
    val potion = new MagicStrengthPotion("Magic Strength Potion")
    val consume = new ConsumePotion("Consume potion", List(potion))
    blackMage.addItem(potion)
    blackMage.addAction(consume)

    val result = blackMage.doAction(consume, potion)
    assert(result)
    assert(blackMage.magicStrengthActive)
  }

  test("A knight cannot use a magic strength potion") {
    val potion = new MagicStrengthPotion("Magic Strength Potion")
    val consume = new ConsumePotion("Consume potion", List(potion))
    knight.addItem(potion)
    knight.addAction(consume)

    val result = knight.doAction(consume, potion)
    assert(!result)
  }

  test("A consumed potion is removed from the inventory") {
    val potion = new HealingPotion("Healing Potion")
    val consume = new ConsumePotion("Consume Potion", List(potion))
    knight.addItem(potion)
    knight.addAction(consume)
    knight.receiveDamage(50)
    assert(knight.doAction(consume, potion))
    assertEquals(knight.hp, 70)
    assert(knight.inventory.isEmpty)
  }

  test("A potion cannot be consumed twice") {
    val potion = new HealingPotion("Healing Potion")
    val consume = new ConsumePotion("Consume Potion", List(potion))
    knight.addItem(potion)
    knight.addAction(consume)
    knight.receiveDamage(50)
    assert(knight.doAction(consume, potion))
    assert(!knight.doAction(consume, potion))
    assertEquals(knight.hp, 70)
  }

  test("A character cannot consume a potion outside its inventory") {
    val potion = new HealingPotion("Healing Potion")
    val consume = new ConsumePotion("Consume Potion", List(potion))
    knight.addAction(consume)
    knight.receiveDamage(50)
    assert(!knight.doAction(consume, potion))
    assertEquals(knight.hp, 50)
  }

  test("A character cannot consume an unavailable potion") {
    val potion = new HealingPotion("Healing Potion")
    val consume = new ConsumePotion("Consume Potion", List.empty)
    knight.addItem(potion)
    knight.addAction(consume)
    assert(!knight.doAction(consume, potion))
    assert(knight.inventory.contains(potion))
  }

  test("An incompatible potion is not removed from the inventory") {
    val potion = new ManaPotion("Mana Potion")
    val consume = new ConsumePotion("Consume Potion", List(potion))
    knight.addItem(potion)
    knight.addAction(consume)
    assert(!knight.doAction(consume, potion))
    assert(knight.inventory.contains(potion))
  }

}
