package io.github.adamwlb.aoc2026.day5.microwave

class Replace(
    private val from: Int,
    private val to: Int,
) : MicrowaveButton {
    override fun equals(other: Any?): Boolean = other is Replace && from == other.from && to == other.to

    override fun hashCode(): Int = 31 * (31 * 5 + from) + to

    override fun press(display: Int): Int = display.toString().replace(from.toString(), to.toString()).toInt()

    override fun toString(): String = "[$from->$to]"
}
