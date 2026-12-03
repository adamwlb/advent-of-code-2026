package io.github.adamwlb.aoc2026.day3

import io.github.adamwlb.aoc2026.common.Point
import io.github.adamwlb.aoc2026.common.Vector
import java.io.File
import kotlin.math.max

class Day3(
    inputPath: String,
) {
    private val treeCoords: List<Point> = parseInput(inputPath)

    fun parseInput(inputPath: String): List<Point> =
        File(inputPath).readLines().flatMapIndexed { row, line ->
            line.mapIndexedNotNull { col, char ->
                if (char == '#') Point(row, col) else null
            }
        }

    fun countSquares(trees: List<Point>): Int {
        val treeSet = trees.toSet()
        val forestSize = getForestSize(trees)
        var count = 0
        for ((row, col) in trees) {
            for (i in 1..forestSize) {
                if (treeSet.contains(Point(row, col + i)) &&
                    treeSet.contains(Point(row + i, col)) &&
                    treeSet.contains(Point(row + i, col + i))
                ) {
                    count++
                }
            }
        }
        return count
    }

    fun countSquaresWithRotations(trees: List<Point>): Int {
        val treeSet = trees.toSet()
        val squares = mutableSetOf<Set<Point>>()
        for (i in trees.indices) {
            for (j in i + 1 until trees.size) {
                val first = trees[i]
                val second = trees[j]
                val vector = getVector(first, second)
                val third = getPointOffsetBy90DegreeVector(first, vector)
                val fourth = getPointOffsetBy90DegreeVector(second, vector)
                if (treeSet.contains(third) && treeSet.contains(fourth)) {
                    squares.add(setOf(first, second, third, fourth))
                }
            }
        }
        return squares.size
    }

    fun getForestSize(trees: Collection<Point>): Int = trees.maxOf { tree -> max(tree.row, tree.col) } + 1

    fun part1(): Int = countSquares(treeCoords)

    fun part2(): Int = countSquaresWithRotations(treeCoords)

    private fun getPointOffsetBy90DegreeVector(
        point: Point,
        vector: Vector
    ): Point {
        return Point(point.row - vector.colDelta, point.col + vector.rowDelta)
    }

    private fun getVector(
        first: Point,
        second: Point
    ): Vector {
        return Vector(first.row - second.row, first.col - second.col)
    }
}
