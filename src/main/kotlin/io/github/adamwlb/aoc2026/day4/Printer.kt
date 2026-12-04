package io.github.adamwlb.aoc2026.day4

class Printer {
    fun instructionsForBarcode(barcode: Barcode): String {
        val colours = barcode.toColours()
        for (i in colours.indices) {
            val candidateLength = i + 1
            val instructionCandidate = candidateForLength(barcode, candidateLength)
            if (instructionCandidate != null) {
                return instructionCandidate
            }
        }
        return barcode.barcode
    }

    fun numberOfInstructionsForBarcode(barcode: Barcode): Int = instructionsForBarcode(barcode).length

    private fun candidateForLength(
        barcode: Barcode,
        candidateLength: Int,
    ): String? {
        val slots = MutableList<Char?>(candidateLength) { null }

        // Fill slots that have to be a certain colour based on the barcode.
        for ((index, colour) in barcode.barcode.withIndex()) {
            if (colour == '?') {
                continue
            }
            val slot = index % candidateLength
            // If a slot has already been filled, no valid candidate for this length exists.
            if (slots[slot] != null && slots[slot] != colour) {
                return null
            }
            slots[slot] = colour
        }

        // We don't care what the colour in a slot is when there are multiple options, use new colour indigo.
        val filler = 'i'
        return slots.joinToString("") { (it ?: filler).toString() }
    }
}
