package io.github.adamwlb.aoc2026.day2

import java.io.File

class Day2(
    inputPath: String,
) {
    private var position: Waypoint = Waypoint.RED
    val inputs: List<Waypoint> = parseInput(inputPath)

    fun parseInput(inputPath: String): List<Waypoint> = File(inputPath).readText().toList().map { Waypoint.fromChar(it) }

    fun getDistance(
        start: Waypoint,
        destination: Waypoint,
    ): Int {
        val startVal = start.toInt()
        val destinationVal = destination.toInt()
        if (startVal < destinationVal) {
            return destinationVal - startVal
        }
        return 6 - (startVal - destinationVal)
    }

    fun part1(): Int =
        inputs.fold(0) { acc, waypoint ->
            val distance = getDistance(position, waypoint)
            position = waypoint
            acc + distance
        }

    fun getFurthestWaypoint(
        start: Waypoint,
        waypoints: List<Waypoint>,
    ): Waypoint =
        waypoints.maxByOrNull { waypoint -> getDistance(start, waypoint) }
            ?: throw IllegalArgumentException("waypoints must not be empty")

    fun part2(): Int {
        val waypoints = inputs.toMutableList()
        var distance = 0
        while (waypoints.isNotEmpty()) {
            val bestWaypoint = getFurthestWaypoint(position, waypoints)
            distance += getDistance(position, bestWaypoint)
            position = bestWaypoint
            waypoints.remove(bestWaypoint)
        }
        return distance
    }

    enum class Waypoint {
        RED,
        ORANGE,
        YELLOW,
        GREEN,
        BLUE,
        VIOLET,
        ;

        fun toInt(): Int =
            when (this) {
                RED -> 0
                ORANGE -> 1
                YELLOW -> 2
                GREEN -> 3
                BLUE -> 4
                VIOLET -> 5
            }

        companion object {
            fun fromChar(c: Char): Waypoint =
                when (c) {
                    'r' -> RED
                    'o' -> ORANGE
                    'y' -> YELLOW
                    'g' -> GREEN
                    'b' -> BLUE
                    'v' -> VIOLET
                    else -> throw IllegalArgumentException("Invalid character for Waypoint: $c")
                }
        }
    }
}
