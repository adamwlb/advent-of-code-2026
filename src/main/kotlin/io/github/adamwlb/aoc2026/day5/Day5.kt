package io.github.adamwlb.aoc2026.day5

import io.github.adamwlb.aoc2026.day5.microwave.Append
import io.github.adamwlb.aoc2026.day5.microwave.Backspace
import io.github.adamwlb.aoc2026.day5.microwave.Divide
import io.github.adamwlb.aoc2026.day5.microwave.MicrowaveButton
import io.github.adamwlb.aoc2026.day5.microwave.Multiply
import io.github.adamwlb.aoc2026.day5.microwave.Octal
import io.github.adamwlb.aoc2026.day5.microwave.Replace
import java.io.File

class Day5(
    inputPath: String,
) {
    val buttons: Set<MicrowaveButton> = parseInput(inputPath)

    fun parseInput(inputPath: String): Set<MicrowaveButton> {
        val input = File(inputPath).readText()
        val tokenPattern = Regex("\\[([^]]+)]")
        val buttons = mutableSetOf<MicrowaveButton>()

        for (match in tokenPattern.findAll(input)) {
            val token = match.groupValues[1]
            val button =
                when {
                    token == "oct" -> Octal()
                    token == "bksp" -> Backspace()
                    token.startsWith("*") -> Multiply(token.drop(1).toInt())
                    token.startsWith("/") -> Divide(token.drop(1).toInt())
                    "->" in token -> {
                        val digits = token.split("->")
                        Replace(digits[0].toInt(), digits[1].toInt())
                    }
                    token.all(Char::isDigit) -> Append(token.toInt())
                    else -> throw IllegalArgumentException("Unknown fancy microwave button: [$token]")
                }

            buttons.add(button)
        }

        return buttons
    }

    fun getReachableNumbersWithPresses(noOfPresses: Int): Set<Int> {
        val reachableNumbers = mutableSetOf(0)

        repeat(noOfPresses) {
            val roundOutputs = mutableSetOf<Int>()
            for (btn in buttons) {
                for (n in reachableNumbers) {
                    val result = btn.press(n)
                    if (result <= 9999) {
                        roundOutputs.add(result)
                    }
                }
            }
            reachableNumbers.addAll(roundOutputs)
        }
        return reachableNumbers
    }

    fun part1(): Int = getReachableNumbersWithPresses(3).sum()

    fun part2(): Int = getReachableNumbersWithPresses(20).sum()
}
