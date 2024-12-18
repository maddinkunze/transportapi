package com.maddin.transportapi.i18n

import com.maddin.transportapi.components.InstructionPosition
import com.maddin.transportapi.components.TurnDirection
import com.maddin.transportapi.components.WalkInstructionEnter
import com.maddin.transportapi.components.WalkInstructionGo
import com.maddin.transportapi.components.WalkInstructionLeave
import com.maddin.transportapi.components.WalkInstructionTurn
import java.util.Locale

val ENGLISH = object : LanguageBuilder {
    override fun translateWalkInstructionGo(instr: WalkInstructionGo, locale: Locale?): String {
        val target = instr.target?.translate(locale)
        val where = instr.where?.translate(locale)
        val dist = instr.distance?.translate(locale)
        val dur = instr.duration?.translate(locale)

        val distF = if (dist.isNullOrBlank()) "" else " $dist" // '1km'
        val durF = if (dur.isNullOrBlank() || true) "" else
            if (distF.isEmpty()) " for $dur" else " ($dur)" // '(12min)' or 'for 12 min'
        val onF = if (where.isNullOrBlank()) "" else " on \"$where\"" // 'on "Baker Street"'
        val untilF = if (target.isNullOrBlank()) "" else " until you reach \"$target\"" // 'until you reach "West Street"'

        // Walk 1km (12min) on "Baker Street" until you reach "West Street"
        return "Walk${distF}${durF}${onF}${untilF}"
    }

    override fun translateWalkInstructionTurn(instr: WalkInstructionTurn, locale: Locale?): String {
        val dir = when(instr.direction) {
            TurnDirection.AROUND -> " around"
            TurnDirection.CLOCKWISE -> " clockwise"
            TurnDirection.COUNTERCLOCKWISE -> " counterclockwise"
            TurnDirection.SLIGHT_LEFT -> " slightly to the left"
            TurnDirection.LEFT -> " to the left"
            TurnDirection.SHARP_LEFT -> " sharply to the left"
            TurnDirection.SLIGHT_RIGHT -> " slightly to the right"
            TurnDirection.RIGHT -> " to the right"
            TurnDirection.SHARP_RIGHT -> " sharply to the right"
            else -> ""
        }
        val angle = instr.angle?.translate(locale)
        val onto = instr.onto?.translate(locale)
        val target = instr.target?.translate(locale)

        val dirAndAngleF = if (angle.isNullOrBlank()) dir else
            if (instr.direction in arrayOf(TurnDirection.CLOCKWISE, TurnDirection.COUNTERCLOCKWISE)) "$angle$dir" else "$dir ($angle)"
        val ontoF = if (onto.isNullOrBlank()) "" else " onto \"$onto\""
        val targetF = if (target.isNullOrBlank()) "" else " until you are looking at \"$target\""

        // Turn to the right (90°) onto "Baker Street" until you are looking at "convention center"
        return "Turn$dirAndAngleF$ontoF$targetF"
    }

    private fun translateInstructionPosition(pos: InstructionPosition?): String {
        return when (pos) {
            InstructionPosition.RIGHT -> " on the right side"
            InstructionPosition.LEFT -> " on the left side"
            InstructionPosition.BACK -> " at the back"
            InstructionPosition.FRONT -> " at the front"
            else -> ""
        }
    }

    override fun translateWalkInstructionEnter(instr: WalkInstructionEnter, locale: Locale?): String {
        val whatF = instr.what.translate(locale)
        val whereF = translateInstructionPosition(instr.where)
        return "Enter \"$whatF\"$whereF"
    }

    override fun translateWalkInstructionLeave(instr: WalkInstructionLeave, locale: Locale?): String {
        val whatF = instr.what.translate(locale)
        val whereF = translateInstructionPosition(instr.where)
        return "Leave \"$whatF\"$whereF"
    }
}