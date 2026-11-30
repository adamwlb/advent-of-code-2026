package io.github.adamwlb.aoc2026.common

import org.junit.jupiter.api.BeforeEach

abstract class DayTest<T : Any>(
    day: Int,
    private val createDay: (String) -> T,
) {
    protected val testInputPath = "src/test/resources/day$day.txt"
    protected lateinit var underTest: T

    @BeforeEach
    fun setup() {
        underTest = createDay(testInputPath)
    }
}
