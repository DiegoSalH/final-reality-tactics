# Final Reality Tactics

## Overview

Final Reality Tactics is a simplified turn-based tactical combat game developed as a semester project for CC3002 — Software Design and Programming Methodologies at the University of Chile.

The project focuses on object-oriented programming, software design patterns, automated testing and the separation of responsibilities between the different components of a game.

It implements the model and controller of the Model-View-Controller (MVC) architecture. No graphical user interface is included.

## Features

### Characters and enemies

- Five character classes: Knight, Archer, Thief, Black Mage and White Mage.
- Enemies with their own combat attributes.
- Health, defense, weight and mana management.
- Character-specific weapon and potion compatibility.
- Individual inventories and available actions.

### Weapons and potions

Five weapon types:

- Sword
- Dagger
- Bow
- Wand
- Staff

Four potion types:

- Healing Potion
- Fortress Potion
- Mana Potion
- Magic Strength Potion

Weapons and potions are managed through character inventories. Successfully consumed potions are removed from the inventory.

### Combat system

- Turn management based on action bars.
- Character and weapon weight affect turn order.
- Physical attacks and magical spells.
- Movement between adjacent panels.
- Weapon equipment and potion consumption.
- Validation of unsuccessful actions without ending the current turn.
- Automatic removal of defeated units after combat actions.
- Game termination when one player loses all their units.

### Game initialization

The game controller uses character factories to randomly generate two groups of characters.

Each generated character receives:

- Random attributes according to its class.
- A compatible equipped weapon.
- Two randomly selected compatible potions.
- An initial inventory.
- A collection of available actions.
- Character-specific spells when applicable.

Both groups are placed on adjacent panels and registered in the turn scheduler.

## Software Design

### Model-View-Controller (MVC)

The project separates game entities and their behavior from the controller responsible for coordinating game initialization, turns and action execution.

### Double Dispatch

Double dispatch is used to resolve interactions between game entities without explicitly checking their concrete types.

It is used for weapon compatibility, potion consumption and interactions between actions, sources and targets.

### Observer

The Observer pattern is used to propagate defeat notifications throughout the game.

When a unit is defeated, its player receives a notification and removes it from its collection of units. When a player loses its last unit, the game controller is notified and marks the game as over.

### Factory Method

The Factory Method pattern encapsulates the creation of weapons, potions and characters.

| Factory | Responsibility | Main client |
|---|---|---|
| WeaponFactory | Creates weapons with random attributes | Character factories |
| PotionFactory | Creates potion instances | Character factories |
| CharacterFactory | Creates characters with initial resources | GameController |

Concrete factories determine which objects are instantiated, allowing clients to work through common interfaces.

### Template Method

AbstractCharacterFactory defines the common character initialization process.

Concrete character factories provide their specific attribute generation, compatible resources and additional actions, while the abstract factory handles the shared initialization logic.

This avoids duplicating the same creation process across character factories.

### Dependency Injection

Random number generators are provided to factories through their constructors.

This allows random generation during gameplay and reproducible behavior during automated testing.

## Project Structure

    src/
    ├── main/
    │   └── scala/
    │       ├── actions/
    │       │   └── spells/
    │       ├── combat/
    │       ├── controller/
    │       ├── exceptions/
    │       ├── factory/
    │       ├── items/
    │       │   ├── potions/
    │       │   └── weapons/
    │       ├── map/
    │       ├── observer/
    │       ├── player/
    │       └── units/
    └── test/
        └── scala/

Production code and automated tests are organized into packages according to their responsibilities.

## Technologies

- Scala 3.8.2
- sbt 1.12.5
- MUnit 1.3.5
- Git
- Scaladoc

## Getting Started

### Requirements

- Java Development Kit (JDK)
- sbt
- Git

### Compilation

Run the following command from the root directory of the repository:

    sbt compile

### Game initialization example

The game can be initialized programmatically through GameController:

    import cl.uchile.dcc.combat.TurnScheduler
    import cl.uchile.dcc.controller.GameController
    import scala.util.Random

    val scheduler = new TurnScheduler()
    val controller = new GameController(scheduler)

    controller.initializeGame(3, new Random(42))
    controller.selectNextUnit()

This example initializes two players with three randomly generated characters each and selects the first unit to act.

## Testing

The project was developed following Test-Driven Development (TDD), using the Red-Green-Refactor cycle.

Automated tests are implemented using MUnit and cover:

- Game entities and their attributes.
- Weapon and potion compatibility.
- Physical attacks and magical spells.
- Movement between panels.
- Turn scheduling and action execution.
- Observer notifications.
- Factory creation and resource initialization.
- Game initialization and termination.
- Invalid actions and edge cases.

To execute all tests:

    sbt test

The project achieves more than 90% test coverage.

## Documentation

The source code is documented in English using Scaladoc.

To generate the documentation:

    sbt doc

## Author

Diego Salinas Hernández

Ingeniería Civil en Computación — Universidad de Chile.

CC3002 — Metodologías de Diseño y Programación, 2026.