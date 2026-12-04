package io.github.adamwlb.aoc2026.day4

import io.github.adamwlb.aoc2026.common.DayTest
import kotlin.test.Test
import kotlin.test.assertEquals

class Day4Test : DayTest<Day4>(4, ::Day4) {
    @Test
    fun `parses sample input`() {
        val expected =
            listOf(
                Barcode("rgbrgbrgbr"),
                Barcode("?rv"),
                Barcode("o??v???y"),
                Barcode("??bg?v??"),
                Barcode("??b?????"),
                Barcode("???"),
            )
        assertEquals(expected, underTest.parseInput(testInputPath))
    }

    @Test
    fun `solves part 1 with sample input`() {
        assertEquals(16, underTest.part1())
    }

    @Test
    fun `solves part 2 with part 2 sample input`() {
        val day2Solver = Day4("src/test/resources/day4-2.txt")
        assertEquals(16, day2Solver.part2())
    }
}
