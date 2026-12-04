package test.aoc2026

import aoc2026.Day4
import org.junit.Assert.assertEquals
import org.junit.Test
import resourceAsList

class Day4Test {

    @Test
    fun testPartOneExample1() {
        val exampleInput = """
            rgbrgbrgbr
            ?rv
            o??v???y
            ??bg?v??
            ??b?????
            ???
        """.trimIndent().split("\n")
        val day4 = Day4(exampleInput)
        assertEquals(16, day4.solvePart1())
    }

    @Test
    fun partOneRealInput() {
        val day4 = Day4(resourceAsList("2026/day4.txt"))
        assertEquals(8101, day4.solvePart1())
    }

    @Test
    fun testPartTwoExample1() {
        val exampleInput = """
            rro??
            ?g
            ?g???
            ??r?????
            ??g?
            ??
            yy?v?o
            ???v
            b?g??
            ?y??v?or
            ????r?o
            ??
            ?????
            ?r??v?r
        """.trimIndent().split("\n")
        val day4 = Day4(exampleInput)
        assertEquals(16, day4.solvePart2())
    }

    @Test
    fun partTwoRealInput() {
        val day4 = Day4(resourceAsList("2026/day4.txt"))
        assertEquals(1628, day4.solvePart2())
    }
}