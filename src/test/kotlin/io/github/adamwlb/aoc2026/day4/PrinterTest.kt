package io.github.adamwlb.aoc2026.day4

import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import kotlin.test.Test
import kotlin.test.assertEquals

class PrinterTest {
    private val underTest = Printer()

    @Test
    fun `gets instructions for simple barcode`() {
        val barcode = Barcode("rgbrgbrgbr")
        val expected = "rgb"
        assertEquals(expected, underTest.instructionsForBarcode(barcode))
    }

    @Test
    fun `gets number of instructions for barcode`() {
        val barcode = Barcode("rgbrgbrgbr")
        assertEquals(3, underTest.numberOfInstructionsForBarcode(barcode))
    }

    @Test
    fun `gets instructions for barcode with illegible colours`() {
        val barcode = Barcode("?rv")
        val expected = "vr"
        assertEquals(expected, underTest.instructionsForBarcode(barcode))
    }

    @ParameterizedTest
    @CsvSource(
        "o??v???y, 5",
        "??bg?v??, 4",
        "??b?????, 1",
        "???, 1",
    )
    fun `gets number of instructions for barcode with multiple options`(
        barcode: String,
        instructions: Int,
    ) {
        val barcode = Barcode(barcode)
        assertEquals(instructions, underTest.numberOfInstructionsForBarcode(barcode))
    }
}
