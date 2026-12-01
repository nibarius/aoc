package aoc2026

import increase
import kotlin.collections.buildMap

class Day1(input: List<String>) {
    private val idToOccurrence = buildMap {
        input.forEach { number ->
            increase(number.toInt())
        }
    }
    private val sorted = idToOccurrence.toList().sortedBy { it.second }.map { it.first }

    fun solvePart1(): Int {
        return sorted.takeLast(3).fold(1) { acc, value -> acc * value }
    }

    fun solvePart2(): Int {
        return sorted.take(3).fold(1) { acc, value -> acc * value }
    }
}