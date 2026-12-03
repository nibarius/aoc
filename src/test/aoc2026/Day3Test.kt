package test.aoc2026

import aoc2026.Day3
import org.junit.Assert.assertEquals
import org.junit.Test
import resourceAsList

class Day3Test {
    @Test
    fun testPartOneExample1() {
        val exampleInput = """
            #.#.#
            .....
            #.#.#
            .....
            #.#.#
        """.trimIndent().split("\n")
        val day3 = Day3(exampleInput)
        assertEquals(5, day3.solvePart1())
    }

    @Test
    fun partOneRealInput() {
        val day3 = Day3(resourceAsList("2026/day3.txt"))
        assertEquals(264, day3.solvePart1())
    }

    @Test
    fun testPartTwoExample1() {
        val exampleInput = """
            #...#
            .....
            .....
            .....
            #...#
        """.trimIndent().split("\n")
        val day3 = Day3(exampleInput)
        assertEquals(1, day3.solvePart2())
    }
    @Test
    fun testPartTwoExample2() {
        val exampleInput = """
            .#...
            ....#
            .....
            #....
            ...#.
        """.trimIndent().split("\n")
        val day3 = Day3(exampleInput)
        assertEquals(1, day3.solvePart2())
    }
    @Test
    fun testPartTwoExample22() {
        val exampleInput = """
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
        """.trimIndent().split("\n")
        val day3 = Day3(exampleInput)
        assertEquals(5, day3.solvePart2())
    }

    @Test
    fun partTwoRealInput() {
        val day3 = Day3(resourceAsList("2026/day3.txt"))
        assertEquals(941, day3.solvePart2())
    }
}