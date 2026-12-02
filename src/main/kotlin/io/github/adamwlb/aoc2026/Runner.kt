package io.github.adamwlb.aoc2026

import io.github.adamwlb.aoc2026.day1.Day1
import io.github.adamwlb.aoc2026.day2.Day2

fun main(args: Array<String>) {
    val day = args.singleOrNull()?.toIntOrNull() ?: error("Please enter a day number")
    when (day) {
        1 -> day1()
        2 -> day2()
        else -> error("Day $day hasn't been completed yet!")
    }
}

fun day1() {
    val inputPath = "src/main/resources/day1.txt"
    println("Day 1 part 1: " + Day1(inputPath).part1())
    println("Day 1 part 2: " + Day1(inputPath).part2())
}

fun day2() {
    val inputPath = "src/main/resources/day2.txt"
    println("Day 2 part 1: " + Day2(inputPath).part1())
    println("Day 2 part 2: " + Day2(inputPath).part2())
}
