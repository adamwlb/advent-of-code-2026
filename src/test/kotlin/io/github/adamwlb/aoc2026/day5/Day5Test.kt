package io.github.adamwlb.aoc2026.day5

import io.github.adamwlb.aoc2026.common.DayTest
import io.github.adamwlb.aoc2026.day5.microwave.Append
import io.github.adamwlb.aoc2026.day5.microwave.Backspace
import io.github.adamwlb.aoc2026.day5.microwave.Divide
import io.github.adamwlb.aoc2026.day5.microwave.Multiply
import io.github.adamwlb.aoc2026.day5.microwave.Octal
import io.github.adamwlb.aoc2026.day5.microwave.Replace
import kotlin.test.Test
import kotlin.test.assertEquals

class Day5Test : DayTest<Day5>(5, ::Day5) {
    @Test
    fun `parses sample input`() {
        val expected =
            setOf(
                Append(9),
                Multiply(9),
                Divide(2),
                Replace(1, 9),
                Octal(),
                Backspace(),
            )
        assertEquals(expected, underTest.parseInput(testInputPath))
    }

    @Test
    fun `solves part 1 with sample input`() {
        assertEquals(4268, underTest.part1())
    }

    @Test
    fun `gets all possible numbers from three button presses`() {
        val expected =
            setOf(
                0,
                1,
                2,
                4,
                5,
                8,
                9,
                11,
                13,
                36,
                40,
                49,
                81,
                89,
                99,
                119,
                121,
                143,
                729,
                819,
                891,
                999,
            )
        assertEquals(expected, underTest.getReachableNumbersWithPresses(3))
    }

    @Test
    fun `solves part 2 with sample input`() {
        assertEquals(35332647, underTest.part2())
    }
}
