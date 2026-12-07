package io.github.adamwlb.aoc2026

import io.github.adamwlb.aoc2026.day1.Day1
import io.github.adamwlb.aoc2026.day2.Day2
import io.github.adamwlb.aoc2026.day3.Day3
import io.github.adamwlb.aoc2026.day4.Day4
import io.github.adamwlb.aoc2026.day5.Day5
import io.github.adamwlb.aoc2026.day6.Day6

fun main(args: Array<String>) {
    val day = args.singleOrNull()?.toIntOrNull() ?: error("Please enter a day number")
    when (day) {
        1 -> day1()
        2 -> day2()
        3 -> day3()
        4 -> day4()
        5 -> day5()
        6 -> day6()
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

fun day3() {
    val inputPath = "src/main/resources/day3.txt"
    println("Day 3 part 1: " + Day3(inputPath).part1())
    println("Day 3 part 2: " + Day3(inputPath).part2())
}

fun day4() {
    val inputPath = "src/main/resources/day4.txt"
    println("Day 4 part 1: " + Day4(inputPath).part1())
    println("Day 4 part 2: " + Day4(inputPath).part2())
}

fun day5() {
    val inputPath = "src/main/resources/day5.txt"
    println("Day 5 part 1: " + Day5(inputPath).part1())
    println("Day 5 part 2: " + Day5(inputPath).part2())
}

fun day6() {
    val inputPath = "src/main/resources/day6.txt"
    println("Day 6 part 1: " + Day6(inputPath).part1())
    println("Day 6 part 2: " + Day6(inputPath).part2())
}
