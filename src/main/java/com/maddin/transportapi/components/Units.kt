package com.maddin.transportapi.components

import com.maddin.transportapi.utils.Translatable
import java.io.Serializable
import java.time.Duration as JDuration
import java.util.Locale
import kotlin.math.roundToInt
import kotlin.math.roundToLong

interface Unit : Serializable, Translatable

interface Distance : Unit {
    companion object {
        fun milesToKm(miles: Double) = 1.60934 * miles
        fun kmToMiles(km: Double) = 0.621371 * km
        fun kmToMeters(km: Double) = 1000 * km
        fun metersToKm(meters: Double) = meters / 1000
    }

    val meters; get() = kmToMeters(km)
    val km: Double
    val kilometers; get() = km
    val miles; get() = kmToMiles(km)

    override fun translate(locale: Locale?): String {
        if (kilometers >= 1) {
            return "${(kilometers*10).roundToInt()/10f} km"
        }
        return "${meters.roundToInt()} m" // TODO
    }
}

open class DistanceImpl private constructor(override val km: Double, override val miles: Double) : Distance {
    constructor(km: Double) : this(km, Distance.kmToMiles(km))
    companion object {
        fun fromMiles(miles: Double) = DistanceImpl(Distance.milesToKm(miles), miles)
        fun fromKm(km: Double) = DistanceImpl(km)
        fun fromMeters(meters: Double) = DistanceImpl(Distance.metersToKm(meters))
    }
}

fun Double.toDistanceKm() = DistanceImpl.fromKm(this)
fun Double.toDistanceMeters() = DistanceImpl.fromMeters(this)
fun Double.toDistanceMiles() = DistanceImpl.fromMiles(this)
fun Float.toDistanceKm() = toDouble().toDistanceKm()
fun Float.toDistanceMeters() = toDouble().toDistanceMeters()
fun Float.toDistanceMiles() = toDouble().toDistanceMiles()
fun Int.toDistanceKm() = toDouble().toDistanceKm()
fun Int.toDistanceMeters() = toDouble().toDistanceMeters()
fun Int.toDistanceMiles() = toDouble().toDistanceMiles()


interface Duration : Unit {
    val duration: JDuration
    val seconds; get() = duration.seconds
    override fun translate(locale: Locale?): String {
        return "$seconds s" // TODO
    }
}

open class DurationImpl(override val duration: JDuration) : Duration {
    companion object {
        fun fromSeconds(seconds: Double) = DurationImpl(JDuration.ofSeconds(seconds.roundToLong(), ((seconds%1000)*1000).roundToLong()))
        fun fromSeconds(seconds: Long) = DurationImpl(JDuration.ofSeconds(seconds))
    }
}

fun Double.toDurationSeconds() = DurationImpl.fromSeconds(this)
fun Float.toDurationSeconds() = toDouble().toDurationSeconds()
fun Long.toDurationSeconds() = DurationImpl.fromSeconds(this)
fun Int.toDurationSeconds() = toLong().toDurationSeconds()


interface Speed : Unit {
    companion object {
        fun mphToKmh(mph: Double) = 1.60934 * mph
        fun kmhToMph(kmh: Double) = 0.621371 * kmh
    }
    val kmh: Double
    val kilometersPerHour; get() = kmh
    val mph: Double; get() = kmhToMph(kmh)
    val milesPerHour; get() = mph

    override fun translate(locale: Locale?): String {
        return "$kmh km/h" // TODO
    }
}
val Speed.isJogging; get() = kmh >= 6.5
val Speed.isRunning; get() = kmh >= 9.5

open class SpeedImpl private constructor(override val kmh: Double, override val mph: Double) : Speed {
    constructor(kmh: Double) : this(kmh, Speed.kmhToMph(kmh))

    companion object {
        fun fromMph(mph: Double) = SpeedImpl(Speed.mphToKmh(mph), mph)
        fun fromKmh(kmh: Double) = SpeedImpl(kmh)
    }
}
fun Double.toSpeedKmh() = SpeedImpl.fromKmh(this)
fun Double.toSpeedMph() = SpeedImpl.fromMph(this)
fun Float.toSpeedKmh() = toDouble().toSpeedKmh()
fun Float.toSpeedMph() = toDouble().toSpeedMph()
fun Int.toSpeedKmh() = toDouble().toSpeedKmh()
fun Int.toSpeedMph() = toDouble().toSpeedMph()


interface Angle : Unit {
    val deg: Double
    val rad: Double; get() = degToRad(deg)

    companion object {
        fun degToRad(deg: Double) = Math.toRadians(deg)
        fun radToDeg(rad: Double) = Math.toDegrees(rad)
    }

    override fun translate(locale: Locale?): String {
        return "$deg°"
    }
}

open class AngleImpl(override val deg: Double) : Angle {
    companion object {
        fun fromDeg(deg: Double) = AngleImpl(deg)
        fun fromRad(rad: Double) = AngleImpl(Angle.radToDeg(rad))
    }
}

fun Double.toAngleDeg() = AngleImpl.fromDeg(this)


enum class TurnDirection(cw: Boolean = false, ccw: Boolean = false) : Serializable {
    UNKNOWN,
    AROUND,

    CLOCKWISE(cw=true),
    COUNTERCLOCKWISE(ccw=true),

    SLIGHT_LEFT(ccw=true),
    LEFT(ccw=true),
    SHARP_LEFT(ccw=true),

    SLIGHT_RIGHT(cw=true),
    RIGHT(cw=true),
    SHARP_RIGHT(cw=true),
}

enum class InstructionPosition : Serializable {
    LEFT,
    RIGHT,
    FRONT,
    BACK
}