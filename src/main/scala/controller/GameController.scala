package cl.uchile.dcc
package controller

import combat.TurnScheduler
import units.GameUnit
import actions.{Action, Target}

import cl.uchile.dcc.exceptions.ActionException

/**
  * Controlador principal del juego.
  * En esta clase debes implementar la lógica que conecta las distintas
  * entidades de tu modelo, maneja los turnos, y ejecuta las acciones.
  */
class GameController(val scheduler: TurnScheduler, val actionBarStep: Double = 1.0) {

  private var _currentUnit: Option[GameUnit] = None

  def currentUnit: Option[GameUnit] = _currentUnit

  def selectNextUnit(): Unit = {
    if (scheduler.units.isEmpty) {
      _currentUnit = None
    } else {
      while (scheduler.nextUnit.isEmpty) {
        scheduler.increaseActionBars(actionBarStep)
      }
      _currentUnit = scheduler.nextUnit
    }
  }

    def availableActions(unit: GameUnit): List[Action] = {
      unit.actions
    }

    def availableCurrentUnitActions: List[Action] = {
      if (_currentUnit.isEmpty) {
        Nil
      } else {
        _currentUnit.get.actions
      }
    }

  def executeAction(action: Action, target: Target): Boolean = {
    if (_currentUnit.isEmpty) {
      false
    } else {
      val unit = _currentUnit.get

      try {
        val success = unit.doAction(action, target)

        if (success) {
          target.defeatedUnits.foreach(unit => scheduler.removeUnit(unit))
          scheduler.resetActionBar(unit)
          _currentUnit = None
        }
        success
      } catch {
        case e: ActionException =>
          println(e.getMessage)
          false
      }
    }
  }

  def reset(): Unit = {
    scheduler.units.foreach(unit => scheduler.resetActionBar(unit))
    _currentUnit = None
  }

}
