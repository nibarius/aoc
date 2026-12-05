package test.aoc2026

import aoc2026.Day5
import org.junit.Assert.assertEquals
import org.junit.Test
import resourceAsList

class Day5Test {
    private val exampleInput = """[9] [*9] [/2] [1->9] [oct] [bksp]""".trimIndent().split("\n")

    @Test
    fun testPartOneExample1() {
        val day5 = Day5(exampleInput)
        assertEquals(4268, day5.solvePart1())
    }

    @Test
    fun partOneRealInput() {
        val day5 = Day5(resourceAsList("2026/day5.txt"))
        assertEquals(17676, day5.solvePart1())
    }

    @Test
    fun testPartTwoExample1() {
        val day5 = Day5(exampleInput)
        assertEquals(35332647, day5.solvePart2())
    }

    @Test
    fun partTwoRealInput() {
        val day5 = Day5(resourceAsList("2026/day5.txt"))
        assertEquals(40180768, day5.solvePart2())
    }
}