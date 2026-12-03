package aoc2026

import AMap
import Pos

class Day3(input: List<String>) {
    val forrest = AMap.parse(input, ignoreChars = listOf('.')).keys

    private fun countSquares(points: Set<Pos>, isTopCorners: (Pos, Pos) -> Boolean): Int {
        return points.sumOf { current ->
            val topRightCandidates = points.filter { isTopCorners(current, it) }
            topRightCandidates.count { candidate ->
                val dx = candidate.x - current.x
                val dy = candidate.y - current.y
                points.contains(Pos(current.x - dy, current.y + dx)) && // Bottom left
                        points.contains(Pos(candidate.x - dy, candidate.y + dx)) // Bottom right
            }
        }
    }

    fun solvePart1(): Int {
        return countSquares(forrest) { topLeft, topRight ->
            // No rotation, the two top corners are on the same y coordinate
            topLeft.x < topRight.x && topLeft.y == topRight.y
        }
    }

    fun solvePart2(): Int {
        return countSquares(forrest) { topLeft, topRight ->
            // Rotation allowed, the right corner may be below the left corner
            topLeft.x < topRight.x && topLeft.y <= topRight.y
        }
    }
}