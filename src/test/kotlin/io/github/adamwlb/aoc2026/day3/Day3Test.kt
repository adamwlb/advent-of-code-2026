package io.github.adamwlb.aoc2026.day3

import io.github.adamwlb.aoc2026.common.DayTest
import io.github.adamwlb.aoc2026.common.Point
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.MethodSource
import java.util.stream.Stream
import kotlin.test.Test
import kotlin.test.assertEquals

class Day3Test : DayTest<Day3>(3, ::Day3) {
    @Test
    fun `parses part 1 sample input`() {
        val expected =
            listOf(
                Point(0, 0),
                Point(0, 2),
                Point(0, 3),
                Point(0, 4),
                Point(1, 1),
                Point(1, 2),
                Point(1, 4),
                Point(2, 0),
                Point(2, 1),
                Point(2, 3),
                Point(2, 4),
                Point(3, 1),
                Point(3, 3),
                Point(4, 1),
                Point(4, 2),
                Point(4, 4),
            )
        assertEquals(expected, underTest.parseInput(testInputPath))
    }

    @ParameterizedTest
    @MethodSource("exampleGridCases")
    fun `counts squares in example grids`(
        trees: List<Point>,
        expectedSquares: Int,
    ) {
        assertEquals(expectedSquares, underTest.countSquares(trees))
    }

    @Test
    fun `calculates size of forest grid`() {
        val sampleGrid =
            getTreeCoordinates(
                "#.###",
                ".##.#",
                "##.##",
                ".#.#.",
                ".##.#",
            )
        assertEquals(5, underTest.getForestSize(sampleGrid))

        val smallGrid =
            getTreeCoordinates(
                "#..#",
                ".##.",
                ".##.",
                "#..#",
            )
        assertEquals(4, underTest.getForestSize(smallGrid))
    }

    @Test
    fun `solves part 1 with sample input`() {
        assertEquals(1, underTest.part1())
    }

    @ParameterizedTest
    @MethodSource("exampleRotationGridCases")
    fun `counts squares at any rotation in example grids`(
        trees: List<Point>,
        expectedSquares: Int,
    ) {
        assertEquals(expectedSquares, underTest.countSquaresWithRotations(trees))
    }

    @Test
    fun `solves part 2 with sample input`() {
        assertEquals(5, underTest.part2())
    }

    companion object {
        @JvmStatic
        fun exampleGridCases(): Stream<Arguments> =
            Stream.of(
                Arguments.of(
                    getTreeCoordinates(
                        "#...#",
                        ".....",
                        ".....",
                        ".....",
                        "#...#",
                    ),
                    1,
                ),
                Arguments.of(
                    getTreeCoordinates(
                        ".#..#",
                        ".....",
                        ".....",
                        ".#..#",
                        ".....",
                    ),
                    1,
                ),
                Arguments.of(
                    getTreeCoordinates(
                        ".....",
                        ".....",
                        ".##..",
                        ".##..",
                        ".....",
                    ),
                    1,
                ),
                Arguments.of(
                    getTreeCoordinates(
                        "#.###",
                        ".##.#",
                        "##.##",
                        ".#.#.",
                        ".##.#",
                    ),
                    1,
                ),
                Arguments.of(
                    getTreeCoordinates(
                        "#..#",
                        ".##.",
                        ".##.",
                        "#..#",
                    ),
                    2,
                ),
                Arguments.of(
                    getTreeCoordinates(
                        "#...#",
                        ".....",
                        "..#.#",
                        ".....",
                        "#.#.#",
                    ),
                    2,
                ),
                Arguments.of(
                    getTreeCoordinates(
                        "#...#..",
                        ".......",
                        "..#...#",
                        ".......",
                        "#...#..",
                        ".......",
                        "..#...#",
                    ),
                    2,
                ),
                Arguments.of(
                    getTreeCoordinates(
                        ".##..",
                        ".##.#",
                        ".....",
                        "#.##.",
                        "..##.",
                    ),
                    2,
                ),
                Arguments.of(
                    getTreeCoordinates(
                        "#.#.#",
                        ".....",
                        "#.#.#",
                        ".....",
                        "#.#.#",
                    ),
                    5,
                ),
                Arguments.of(
                    getTreeCoordinates(
                        "#####",
                        "#####",
                        "#####",
                        "#####",
                        "#####",
                    ),
                    30,
                ),
            )

        @JvmStatic
        fun exampleRotationGridCases(): Stream<Arguments> =
            Stream.of(
                Arguments.of(
                    getTreeCoordinates(
                        "#...#",
                        ".....",
                        ".....",
                        ".....",
                        "#...#",
                    ),
                    1,
                ),
                Arguments.of(
                    getTreeCoordinates(
                        ".#...",
                        "....#",
                        ".....",
                        "#....",
                        "...#.",
                    ),
                    1,
                ),
                Arguments.of(
                    getTreeCoordinates(
                        "..#..",
                        ".....",
                        "#...#",
                        ".....",
                        "..#..",
                    ),
                    1,
                ),
                Arguments.of(
                    getTreeCoordinates(
                        "....#..",
                        ".......",
                        "#......",
                        ".......",
                        "......#",
                        ".......",
                        "..#....",
                    ),
                    1,
                ),
                Arguments.of(
                    getTreeCoordinates(
                        "#..#..#",
                        ".......",
                        ".......",
                        "#..#..#",
                        ".......",
                        ".......",
                        "#..#..#",
                    ),
                    6,
                ),
                Arguments.of(
                    getTreeCoordinates(
                        "..#....",
                        "....#..",
                        ".#....#",
                        "...#...",
                        "#....#.",
                        "..#....",
                        "....#..",
                    ),
                    6,
                ),
                Arguments.of(
                    getTreeCoordinates(
                        "#.###",
                        ".##.#",
                        "##.##",
                        ".#.#.",
                        ".##.#",
                    ),
                    5,
                ),
                Arguments.of(
                    getTreeCoordinates(
                        "#######",
                        "#######",
                        "#######",
                        "#######",
                        "#######",
                        "#######",
                        "#######",
                    ),
                    196,
                ),
            )

        private fun getTreeCoordinates(vararg rows: String): List<Point> =
            rows.flatMapIndexed { row, line ->
                line.mapIndexedNotNull { col, character ->
                    if (character == '#') Point(row, col) else null
                }
            }
    }
}
