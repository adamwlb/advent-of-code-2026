package io.github.adamwlb.aoc2026.day5.microwave

class Backspace : MicrowaveButton {
    override fun equals(other: Any?): Boolean = other is Backspace

    override fun hashCode(): Int = 1

    override fun press(display: Int): Int {
        val currentString = display.toString()
        if (currentString.length == 1) {
            return 0
        }
        return currentString.slice(0 until currentString.length - 1).toInt()
    }

    override fun toString(): String = "[bksp]"
}
