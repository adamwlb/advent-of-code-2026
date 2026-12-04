package io.github.adamwlb.aoc2026.day4

data class Barcode(
    val barcode: String,
) {
    fun toColours(): List<Char> = barcode.toList()
}
