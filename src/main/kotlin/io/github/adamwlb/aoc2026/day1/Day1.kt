package io.github.adamwlb.aoc2026.day1

import java.io.File

class Day1(
    inputPath: String,
) {
    private val containerIds: List<Int> = parseInput(inputPath)

    fun parseInput(inputPath: String): List<Int> = File(inputPath).readLines().map { it.toInt() }

    fun findThreeMostCommon(): List<Int> {
        val containersByWeight = containerIds.groupingBy { it }.eachCount()
        return containersByWeight.entries
            .sortedByDescending { it.value }
            .take(3)
            .map { it.key }
    }

    fun part1(): Int = findThreeMostCommon().reduceRight { a, b -> a * b }

    fun findThreeLeastCommon(): List<Int> {
        val containersByWeight = containerIds.groupingBy { it }.eachCount()
        return containersByWeight.entries
            .sortedBy { it.value }
            .take(3)
            .map { it.key }
    }

    fun part2(): Int = findThreeLeastCommon().reduceRight { a, b -> a * b }
}
