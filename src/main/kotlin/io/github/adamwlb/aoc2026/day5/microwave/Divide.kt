package io.github.adamwlb.aoc2026.day5.microwave

class Divide(
    private val number: Int,
) : MicrowaveButton {
    override fun equals(other: Any?): Boolean = other is Divide && number == other.number

    override fun hashCode(): Int = 31 * 2 + number

    override fun press(display: Int): Int = display / number

    override fun toString(): String = "[/$number]"
}
