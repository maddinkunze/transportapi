@file:Suppress("SpellCheckingInspection")

package com.maddin.transportapi.i18n

import com.maddin.transportapi.components.InstructionPosition
import com.maddin.transportapi.components.TurnDirection
import com.maddin.transportapi.components.WalkInstructionEnter
import com.maddin.transportapi.components.WalkInstructionGo
import com.maddin.transportapi.components.WalkInstructionLeave
import com.maddin.transportapi.components.WalkInstructionTurn
import java.util.Locale

val GERMAN = object : LanguageBuilder {
    override fun translateWalkInstructionGo(instr: WalkInstructionGo, locale: Locale?): String {
        val target = instr.target?.translate(locale)
        val where = instr.where?.translate(locale)
        val dist = instr.distance?.translate(locale)
        val dur = instr.duration?.translate(locale)

        val distF = if (dist.isNullOrBlank()) "" else dist // '1km'
        val durF = if (dur.isNullOrBlank() || true) "" else
            if (distF.isBlank()) "$dur" else " ($dur)" // '(12min)' or 'for 12 min'
        val onPrefix = if (distF.isBlank() && durF.isBlank()) "Auf" else " auf"
        val onF = if (where.isNullOrBlank()) "" else "$onPrefix \"$where\"" // 'auf "Bahnhofstraße"'
        val untilPrefix = if (distF.isBlank() && durF.isBlank() && onF.isBlank()) "Bis" else " bis"
        val untilF = if (target.isNullOrBlank()) "" else "$untilPrefix \"$target\"" // 'bis "Weststraße"'
        val walkVerb = if (distF.isBlank() && durF.isBlank() && onF.isBlank() && untilF.isBlank()) "Laufen"
            else if (onF.isBlank() && untilF.isBlank()) " geradeaus laufen"
            else " laufen"

        // 1km (12min) auf "Bahnhofstraße" bis "Weststraße" laufen
        return "$distF$durF$onF$untilF$walkVerb"
    }

    override fun translateWalkInstructionTurn(instr: WalkInstructionTurn, locale: Locale?): String {
        val angle = instr.angle?.translate(locale)
        val onto = instr.onto?.translate(locale)
        val target = instr.target?.translate(locale)

        val angleF = if (angle.isNullOrBlank()) "" else " ($angle)"
        val angleF1 = if (angle.isNullOrBlank()) "Drehen" else "Um $angle drehen"
        val ontoF = if (onto.isNullOrBlank()) "" else " auf \"$onto\""
        val ontoF1 = if (onto.isNullOrBlank()) "" else "Auf \"$onto\""
        val targetF = if (target.isNullOrBlank()) "" else " in Richtung \"$target\""
        val targetF1 = if (target.isNullOrBlank()) "" else "In Richtung \"$target\""
        val ontoTargetF = if (ontoF.isBlank() && targetF.isBlank()) "" else " und$ontoF$targetF abbiegen"
        val ontoTargetF1 = if (ontoF1.isBlank()) targetF1 else "$ontoF1$targetF"

        // Nach rechts (90°) auf "Bahnhofstraße" in Richtung "Rathaus" abbiegen
        return when(instr.direction) {
            TurnDirection.AROUND -> "Umdrehen$angleF$ontoTargetF"
            TurnDirection.CLOCKWISE -> "Im Uhrzeigersinn$angleF drehen$ontoTargetF"
            TurnDirection.COUNTERCLOCKWISE -> "Gegen den Uhrzeigersinn$angleF drehen$ontoTargetF"
            TurnDirection.SLIGHT_LEFT -> "Leicht nach links$angleF$ontoF$targetF abbiegen"
            TurnDirection.LEFT -> "Nach links$angleF$ontoF$targetF abbiegen"
            TurnDirection.SHARP_LEFT -> "Scharf nach links$angleF$ontoF$targetF abbiegen"
            TurnDirection.SLIGHT_RIGHT -> "Leicht nach rechts$angleF$ontoF$targetF abbiegen"
            TurnDirection.RIGHT -> "Nach rechts$angleF$ontoF$targetF abbiegen"
            TurnDirection.SHARP_RIGHT -> "Scharf nach rechts$angleF$ontoF$targetF abbiegen"
            else -> if (ontoTargetF1.isBlank()) angleF1 else "$ontoTargetF1 abbiegen$angleF"
        }
    }

    private fun translateInstructionPosition(pos: InstructionPosition?): String {
        return when (pos) {
            InstructionPosition.RIGHT -> " rechts"
            InstructionPosition.LEFT -> " links"
            InstructionPosition.BACK -> " hinten"
            InstructionPosition.FRONT -> " vorne"
            else -> ""
        }
    }

    override fun translateWalkInstructionEnter(instr: WalkInstructionEnter, locale: Locale?): String {
        val whatF = instr.what.translate(locale)
        val whereF = translateInstructionPosition(instr.where)
        return "\"$whatF\"$whereF betreten"
    }

    override fun translateWalkInstructionLeave(instr: WalkInstructionLeave, locale: Locale?): String {
        val whatF = instr.what.translate(locale)
        val whereF = translateInstructionPosition(instr.where)
        return "\"$whatF\"$whereF verlassen"
    }
}