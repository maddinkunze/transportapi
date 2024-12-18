package com.maddin.transportapi.i18n

import com.maddin.transportapi.components.WalkInstruction
import com.maddin.transportapi.components.WalkInstructionEnter
import com.maddin.transportapi.components.WalkInstructionGo
import com.maddin.transportapi.components.WalkInstructionLeave
import com.maddin.transportapi.components.WalkInstructionTurn
import java.util.Locale

interface LanguageBuilder {
    companion object {
        fun getBuilder(locale: Locale? = null): LanguageBuilder {
            return when(locale?.isO3Language) {
                Locale.GERMAN.isO3Language -> GERMAN
                else -> ENGLISH
            }
        }
        fun translateWalkInstruction(instr: WalkInstruction, locale: Locale? = null) = getBuilder(locale).translateWalkInstruction(instr, locale)
    }

    fun translateWalkInstruction(instr: WalkInstruction, locale: Locale? = null): String {
        return when(instr) {
            is WalkInstructionGo -> translateWalkInstructionGo(instr, locale)
            is WalkInstructionTurn -> translateWalkInstructionTurn(instr, locale)
            is WalkInstructionEnter -> translateWalkInstructionEnter(instr, locale)
            is WalkInstructionLeave -> translateWalkInstructionLeave(instr, locale)
        }
    }
    fun translateWalkInstructionGo(instr: WalkInstructionGo, locale: Locale? = null): String
    fun translateWalkInstructionTurn(instr: WalkInstructionTurn, locale: Locale? = null): String
    fun translateWalkInstructionEnter(instr: WalkInstructionEnter, locale: Locale? = null): String
    fun translateWalkInstructionLeave(instr: WalkInstructionLeave, locale: Locale? = null): String
}