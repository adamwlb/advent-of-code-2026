package io.github.adamwlb.aoc2026.day6

import io.github.adamwlb.aoc2026.common.DayTest
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class Day6Test : DayTest<Day6>(6, ::Day6) {
    @Test
    fun `parses sample input`() {
        val expected =
            setOf(
                Instruction(7, setOf(8)),
                Instruction(6, setOf(9, 8)),
                Instruction(1, setOf(4, 6)),
                Instruction(5, setOf(7, 6, 2)),
                Instruction(9, setOf(2, 4)),
                Instruction(3, setOf(1)),
                Instruction(8, setOf(3)),
            )
        assertEquals(expected, underTest.parseInput(testInputPath))
    }

    @Test
    fun `builds complete light map`() {
        val instructions = underTest.parseInput(testInputPath)
        val expected =
            mapOf(
                Pair(1, setOf(3, 4, 6)),
                Pair(2, setOf(5, 9)),
                Pair(3, setOf(1, 8)),
                Pair(4, setOf(1, 9)),
                Pair(5, setOf(2, 6, 7)),
                Pair(6, setOf(1, 5, 8, 9)),
                Pair(7, setOf(5, 8)),
                Pair(8, setOf(3, 6, 7)),
                Pair(9, setOf(2, 4, 6)),
            )
        assertEquals(expected, underTest.buildLightMap(instructions))
    }

    @Test
    fun `builds map of distances to every light for a given start`() {
        val lightMap = underTest.buildLightMap(underTest.parseInput(testInputPath))
        val startLamp = 1
        val expected =
            mapOf(
                Pair(1, 0),
                Pair(2, 3),
                Pair(3, 1),
                Pair(4, 1),
                Pair(5, 2),
                Pair(6, 1),
                Pair(7, 3),
                Pair(8, 2),
                Pair(9, 2),
            )
        assertEquals(expected, underTest.distancesFrom(lightMap, startLamp))
    }

    @Test
    fun `solves part 1 with sample input`() {
        assertEquals(6, underTest.part1())
    }

    @Test
    fun `solves part 2 with sample input`() {
        assertEquals("12,22", underTest.part2())
    }
}
