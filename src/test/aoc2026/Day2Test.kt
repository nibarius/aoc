package test.aoc2026

import aoc2026.Day2
import org.junit.Assert.assertEquals
import org.junit.Test
import resourceAsList

class Day2Test {
    @Test
    fun testPartOneExample1() {
        val day2 = Day2(listOf("roygbv"))
        assertEquals(11, day2.solvePart1())
    }
    @Test
    fun testPartOneExample2() {
        val day2 = Day2(listOf("vbgyor"))
        assertEquals(30, day2.solvePart1())
    }
    @Test
    fun testPartOneExample3() {
        val day2 = Day2(listOf("vvvvvv"))
        assertEquals(35, day2.solvePart1())
    }

    @Test
    fun partOneRealInput() {
        val day2 = Day2(resourceAsList("2026/day2.txt"))
        assertEquals(3582, day2.solvePart1())
    }

    @Test
    fun testPartTwoExample1() {
        val day2 = Day2(listOf("rybryb"))
        assertEquals(32, day2.solvePart2())
    }
    @Test
    fun testPartTwoExample2() {
        val day2 = Day2(listOf("vrvbvg"))
        assertEquals(33, day2.solvePart2())
    }
    @Test
    fun testPartTwoExample3() {
        val day2 = Day2(listOf("groovyyoyo"))
        assertEquals(55, day2.solvePart2())
    }
    @Test
    fun testPartTwoExample4() {
        val day2 = Day2(listOf("roygbvroygbvroygbv"))
        assertEquals(103, day2.solvePart2())
    }

    @Test
    fun partTwoRealInput() {
        val day2 = Day2(resourceAsList("2026/day2.txt"))
        assertEquals(5695, day2.solvePart2())
    }
}