package io.github.adamwlb.aoc2026.day4

import java.io.File

class Day4(
    inputPath: String,
) {
    private val barcodes = parseInput(inputPath)
    private val printer = Printer()

    fun parseInput(inputPath: String): List<Barcode> = File(inputPath).readLines().map { Barcode(it) }

    fun part1(): Int = barcodes.sumOf { printer.numberOfInstructionsForBarcode(it) }

    fun part2(): Int {
        val longBarcode = Barcode(barcodes.joinToString("") { it.barcode })
        return printer.numberOfInstructionsForBarcode(longBarcode)
    }
}
