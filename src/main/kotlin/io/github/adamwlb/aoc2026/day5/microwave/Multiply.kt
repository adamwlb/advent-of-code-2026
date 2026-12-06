package io.github.adamwlb.aoc2026.day5.microwave

class Multiply(
    private val number: Int,
) : MicrowaveButton {
    override fun equals(other: Any?): Boolean = other is Multiply && number == other.number

    override fun hashCode(): Int = 31 * 3 + number

    override fun press(display: Int): Int = display * number

    override fun toString(): String = "[*$number]"
}
