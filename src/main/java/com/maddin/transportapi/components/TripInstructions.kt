package com.maddin.transportapi.components

import com.maddin.transportapi.i18n.LanguageBuilder
import com.maddin.transportapi.utils.Translatable
import java.io.Serializable
import java.util.Locale

sealed interface TripInstruction : Serializable, Translatable {
    val path: List<Location>?; get() = null

}

sealed interface WalkInstruction : TripInstruction {
    override fun translate(locale: Locale?) = LanguageBuilder.translateWalkInstruction(this, locale)
}

@Suppress("MemberVisibilityCanBePrivate")
open class WalkInstructionLeave(
    val what: Translatable,
    val where: InstructionPosition? = null,
    val onto: Translatable? = null,
    override val path: List<Location>? = null
) : WalkInstruction {
    constructor(what: Translatable, where: InstructionPosition?=null, onto: Translatable? = null, location: Location) : this(what, where, onto, listOf(location))

    /*companion object {
        val ACTION_LEAVE by SameName
        val ACTION_LEAVE_EXIT by SameName
        val ACTION_LEAVE_ONTO by SameName
        val ACTION_LEAVE_EXIT_ONTO by SameName

        init {
            defaultTranslations[ACTION_LEAVE] = "Leave %s"
            defaultTranslations[ACTION_LEAVE_EXIT] = "Leave %s (%s)"
            defaultTranslations[ACTION_LEAVE_ONTO] = "Leave %s onto \"%s\""
            defaultTranslations[ACTION_LEAVE_EXIT_ONTO] = "Leave %s (%s) onto \"%s\""
        }
    }*/

    /*private val whereValid = (where != null)
    private val ontoValid = (onto != null)*/

    /*private val mode = when {
        whereValid && ontoValid -> ACTION_LEAVE_EXIT_ONTO
        whereValid -> ACTION_LEAVE_EXIT
        ontoValid -> ACTION_LEAVE_ONTO
        else -> ACTION_LEAVE
    }*/

    /*override val template: String = mode
    override val values: Array<Translatable> = when (mode) {
        ACTION_LEAVE -> arrayOf(what)
        ACTION_LEAVE_EXIT -> arrayOf(what, where!!)
        ACTION_LEAVE_ONTO -> arrayOf(what, onto!!)
        ACTION_LEAVE_EXIT_ONTO -> arrayOf(what, where!!, onto!!)
        else -> arrayOf()
    }*/
}

@Suppress("MemberVisibilityCanBePrivate")
open class WalkInstructionEnter (
    val what: Translatable,
    val where: InstructionPosition? = null,
    override val path: List<Location>? = null
) : WalkInstruction {
    constructor(what: Translatable, where: InstructionPosition?=null, location: Location) : this(what, where, listOf(location))

    /*companion object {
        val ACTION_ENTER by SameName
        val ACTION_ENTER_ENTRY by SameName

        init {
            defaultTranslations[ACTION_ENTER] = "Enter %s"
            defaultTranslations[ACTION_ENTER_ENTRY] = "Enter %s (%s)"
        }
    }*/

    /*private val mode = when {
        (where != null) -> ACTION_ENTER_ENTRY
        else -> ACTION_ENTER
    }*/

    /*override val template: String = mode
    override val values: Array<Translatable> = when (mode) {
        ACTION_ENTER -> arrayOf(what)
        ACTION_ENTER_ENTRY -> arrayOf(what, where!!)
        else -> arrayOf()
    }*/
}

@Suppress("MemberVisibilityCanBePrivate")
open class WalkInstructionGo(
    val distance: Distance? = null,
    val duration: Duration? = null,
    val where: Translatable? = null,
    val target: Translatable? = null,
    override val path: List<Location>? = null
) : WalkInstruction

// TODO
/*open class WalkInstructionStairs : WalkInstructionImpl() {
    override val template: String = when {
        false -> ""
        else -> ""
    }
}
open class WalkInstructionEscalator : WalkInstructionImpl() {
    override val template: String = when {
        false -> ""
        else -> ""
    }
}
open class WalkInstructionElevator : WalkInstructionImpl() {
    override val template: String = when {
        false -> ""
        else -> ""
    }
}
open class WalkInstructionWait(val until: LocalDateTime? = null, val event: TranslateFun? = null, val duration: Long? = null) : WalkInstructionImpl() {
    override val template: String = when {
        false -> ""
        else -> ""
    }
}*/

@Suppress("MemberVisibilityCanBePrivate")
open class WalkInstructionTurn(
    val direction: TurnDirection? = null,
    val angle: Angle? = null,
    val onto: Translatable? = null,
    val target: Translatable? = null,
    override val path: List<Location>? = null
): WalkInstruction {
    constructor(direction: TurnDirection? = null, angle: Angle? = null, onto: Translatable? = null, target: Translatable? = null, location: Location) : this(direction, angle, onto, target, listOf(location))
}

open class InstructedTripConnection(
    id: ConnectionIdentifier? = null,
    stops: List<Stop>,
    open val instructions: List<TripInstruction>? = null,
    modeOfTransport: ModeOfTransport? = null,
    path: List<LocationLatLon>? = null,
    flags: Int = Connection.FLAG_NONE
) : TripConnectionImpl(id=id, stops=stops, modeOfTransport=modeOfTransport, path=path, flags=flags)

class TripWalkConnection(
    id: ConnectionIdentifier? = null,
    stops: List<Stop>,
    override val instructions: List<WalkInstruction>? = null,
    modeOfTransport: ModeOfTransport? = DEFAULT_VEHICLE_WALK,
    path: List<LocationLatLon>? = null,
    flags: Int = Connection.FLAG_NONE
) : InstructedTripConnection(id=id, stops=stops, instructions=instructions, modeOfTransport=modeOfTransport, path=path, flags=flags) {
    companion object {
        val DEFAULT_VEHICLE_WALK = MOTImpl(motType=MOTTypes.WALK)
        val DEFAULT_VEHICLE_INTERCHANGE = MOTImpl(motType=MOTTypes.INTERCHANGE)
    }
}
