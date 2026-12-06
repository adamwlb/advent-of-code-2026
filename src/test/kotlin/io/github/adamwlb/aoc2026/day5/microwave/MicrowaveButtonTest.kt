package io.github.adamwlb.aoc2026.day5.microwave

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class MicrowaveButtonTest {
    @Test
    fun `appends to value`() {
        val button: MicrowaveButton = Append(1)
        assertEquals(21, button.press(2))
    }

    @Test
    fun `replaces zero with number when appending`() {
        val button: MicrowaveButton = Append(1)
        assertEquals(1, button.press(0))
        assertEquals(11, button.press(1))
    }

    @Test
    fun `multiples displayed value`() {
        val button: MicrowaveButton = Multiply(11)
        assertEquals(1353, button.press(123))
    }

    @Test
    fun `divides displayed value rounded down`() {
        val button: MicrowaveButton = Divide(7)
        assertEquals(16, button.press(118))
        assertEquals(2, button.press(16))
    }

    @Test
    fun `replaces instances of number`() {
        val button: MicrowaveButton = Replace(1, 8)
        assertEquals(808, button.press(101))
    }

    @Test
    fun `changes to octal representation`() {
        val button: MicrowaveButton = Octal()
        assertEquals(173, button.press(123))
        assertEquals(255, button.press(173))
    }

    @Test
    fun `removes rightmost digit`() {
        val button: MicrowaveButton = Backspace()
        assertEquals(2, button.press(26))
    }

    @Test
    fun `backspace on single digit becomes zero`() {
        val button: MicrowaveButton = Backspace()
        assertEquals(0, button.press(2))
    }
}
