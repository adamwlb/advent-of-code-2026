package io.github.adamwlb.aoc2026.day2

import io.github.adamwlb.aoc2026.common.DayTest
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.CsvSource
import org.junit.jupiter.params.provider.MethodSource
import java.util.stream.Stream
import kotlin.test.Test
import kotlin.test.assertEquals

class Day2Test : DayTest<Day2>(2, ::Day2) {
    @Test
    fun `parses part 1 sample input`() {
        val expected = listOf(Day2.Waypoint.ORANGE, Day2.Waypoint.BLUE, Day2.Waypoint.BLUE, Day2.Waypoint.VIOLET, Day2.Waypoint.BLUE)
        assertEquals(expected, underTest.parseInput(testInputPath))
    }

    @ParameterizedTest
    @CsvSource(
        "RED, ORANGE, 1",
        "ORANGE, BLUE, 3",
        "BLUE, BLUE, 6",
        "BLUE, VIOLET, 1",
        "VIOLET, BLUE, 5",
        "ORANGE, VIOLET, 4",
        "YELLOW, BLUE, 2",
        "VIOLET, RED, 1",
        "YELLOW, ORANGE, 5",
        "BLUE, YELLOW, 4",
    )
    fun `gets distance to next waypoint`(
        from: Day2.Waypoint,
        to: Day2.Waypoint,
        expectedDistance: Int,
    ) {
        assertEquals(expectedDistance, underTest.getDistance(from, to))
    }

    @Test
    fun `solves part 1 with sample input`() {
        assertEquals(16, underTest.part1())
    }

    @Test
    fun `parses part 2 sample input`() {
        val part2SampleInput = "src/test/resources/day2-2.txt"
        val expected =
            listOf(Day2.Waypoint.RED, Day2.Waypoint.YELLOW, Day2.Waypoint.BLUE, Day2.Waypoint.RED, Day2.Waypoint.YELLOW, Day2.Waypoint.BLUE)
        assertEquals(expected, underTest.parseInput(part2SampleInput))
    }

    @ParameterizedTest
    @MethodSource("furthestWaypointCases")
    fun `gets furthest possible waypoint`(
        start: Day2.Waypoint,
        waypoints: List<Day2.Waypoint>,
        expected: Day2.Waypoint,
    ) {
        assertEquals(expected, underTest.getFurthestWaypoint(start, waypoints))
    }

    @Test
    fun `solves part 2 with sample input`() {
        val part2Solver = Day2("src/test/resources/day2-2.txt")
        assertEquals(32, part2Solver.part2())
    }

    companion object {
        @JvmStatic
        fun furthestWaypointCases(): Stream<Arguments> =
            Stream.of(
                Arguments.of(
                    Day2.Waypoint.RED,
                    listOf(
                        Day2.Waypoint.RED,
                        Day2.Waypoint.YELLOW,
                        Day2.Waypoint.BLUE,
                        Day2.Waypoint.RED,
                        Day2.Waypoint.YELLOW,
                        Day2.Waypoint.BLUE,
                    ),
                    Day2.Waypoint.RED,
                ),
                Arguments.of(
                    Day2.Waypoint.RED,
                    listOf(Day2.Waypoint.YELLOW, Day2.Waypoint.BLUE, Day2.Waypoint.RED, Day2.Waypoint.YELLOW, Day2.Waypoint.BLUE),
                    Day2.Waypoint.RED,
                ),
                Arguments.of(
                    Day2.Waypoint.RED,
                    listOf(Day2.Waypoint.YELLOW, Day2.Waypoint.BLUE, Day2.Waypoint.YELLOW, Day2.Waypoint.BLUE),
                    Day2.Waypoint.BLUE,
                ),
                Arguments.of(
                    Day2.Waypoint.BLUE,
                    listOf(Day2.Waypoint.YELLOW, Day2.Waypoint.YELLOW, Day2.Waypoint.BLUE),
                    Day2.Waypoint.BLUE,
                ),
                Arguments.of(
                    Day2.Waypoint.BLUE,
                    listOf(Day2.Waypoint.YELLOW, Day2.Waypoint.YELLOW),
                    Day2.Waypoint.YELLOW,
                ),
            )
    }
}
