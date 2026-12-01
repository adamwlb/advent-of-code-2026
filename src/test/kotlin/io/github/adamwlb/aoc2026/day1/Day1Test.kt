package io.github.adamwlb.aoc2026.day1

import io.github.adamwlb.aoc2026.common.DayTest
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import kotlin.test.assertTrue

class Day1Test : DayTest<Day1>(1, ::Day1) {
    @Test
    fun `parses sample input`() {
        val expected =
            listOf(
                57,
                57,
                55,
                57,
                76,
                78,
                57,
                45,
                43,
                78,
                43,
                76,
                43,
                78,
                57,
                45,
                57,
                76,
                43,
                43,
                76,
            )
        assertEquals(expected, underTest.parseInput(testInputPath))
    }

    @Test
    fun `finds three most common container weights`() {
        val expected = listOf(76, 57, 43)
        assertTrue(underTest.findThreeMostCommon().containsAll(expected))
    }

    @Test
    fun `solves part 1 with sample input`() {
        assertEquals(186276, underTest.part1())
    }

    @Test
    fun `finds three least common container weights`() {
        val expected = listOf(45, 78, 55)
        assertTrue(underTest.findThreeLeastCommon().containsAll(expected))
    }

    @Test
    fun `solves part 2 with sample input`() {
        assertEquals(193050, underTest.part2())
    }
}
