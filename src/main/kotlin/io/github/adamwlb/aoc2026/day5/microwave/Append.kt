package io.github.adamwlb.aoc2026.day5.microwave

class Append(
    private val number: Int,
) : MicrowaveButton {
    override fun equals(other: Any?): Boolean = other is Append && number == other.number

    override fun hashCode(): Int = 31 + number

    override fun press(display: Int): Int {
        if (display == 0) {
            return number
        }
        return (display.toString() + number.toString()).toInt()
    }

    override fun toString(): String = "[$number]"
}
