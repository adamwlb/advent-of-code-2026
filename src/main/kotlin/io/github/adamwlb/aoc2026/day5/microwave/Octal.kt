package io.github.adamwlb.aoc2026.day5.microwave

class Octal : MicrowaveButton {
    override fun equals(other: Any?): Boolean = other is Octal

    override fun hashCode(): Int = 4

    override fun press(display: Int): Int = display.toString(8).toInt()

    override fun toString(): String = "[oct]"
}
