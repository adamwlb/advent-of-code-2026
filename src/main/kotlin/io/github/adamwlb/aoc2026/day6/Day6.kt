package io.github.adamwlb.aoc2026.day6

import java.io.File

class Day6(
    inputPath: String,
) {
    private val instructions = parseInput(inputPath)

    fun parseInput(inputPath: String): Set<Instruction> =
        File(inputPath)
            .readLines()
            .map { line ->
                val (light, connections) = line.split("-")
                Instruction(
                    light.toInt(),
                    connections.split(',').map(String::toInt).toSet(),
                )
            }.toSet()

    fun buildLightMap(instructions: Set<Instruction>): Map<Int, Set<Int>> {
        val map = mutableMapOf<Int, MutableSet<Int>>()
        for ((light, connections) in instructions) {
            map.getOrPut(light) { mutableSetOf() }
            for (neighbour in connections) {
                map.getOrPut(light) { mutableSetOf() }.add(neighbour)
                map.getOrPut(neighbour) { mutableSetOf() }.add(light)
            }
        }
        return map
    }

    fun distancesFrom(
        lightMap: Map<Int, Set<Int>>,
        start: Int,
    ): Map<Int, Int> {
        val distances = mutableMapOf(start to 0)
        val queue = ArrayDeque<Int>()
        queue.addLast(start)
        while (queue.isNotEmpty()) {
            val current = queue.removeFirst()
            for (neighbour in lightMap[current].orEmpty()) {
                if (neighbour !in distances) {
                    distances[neighbour] = distances.getValue(current) + 1
                    queue.addLast(neighbour)
                }
            }
        }
        return distances
    }

    fun part1(): Int {
        val lightMap = buildLightMap(instructions)
        val allLights = lightMap.keys
        val farthestDistances = mutableMapOf<Int, Int>()
        for (light in allLights) {
            val stepsToOtherLights = distancesFrom(lightMap, light)
            farthestDistances[light] = stepsToOtherLights.values.max()
        }
        return farthestDistances.minBy { it.value }.key
    }

    fun part2(): String = "0,0"
}
