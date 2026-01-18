package aoc2025

import Grid
import Pos

class Day12(input: List<String>) {
    val shapes = input.map { it.split("\n") }.takeWhile { it.first().last() == ':' }
        .map {
            val shape = it.drop(1)
            Grid.parse(shape)
        }

    // list of Pair< Pair< x, y >, List<Presents> >
    val regions = input.last().split("\n")
        .map { line ->
            val size = line.substringBefore("x").toInt() to line.substringAfter("x").substringBefore(":").toInt()
            val presents = line.substringAfter(": ").split(" ").map { it.toInt() }
            size to presents
        }

    // all the different variants of the different shapes
    val allVariantsRaw = shapes.map { shape ->
        Grid.possibleTransformations.map { shape.transformed(it) }.toSet()
    }

    // List of all shapes, each shape has a list of all variants, each variant is a set of Pos
    val allVariants = allVariantsRaw.map {
        it.map { grid ->
            grid.keys.filter { pos -> grid[pos] == '#' }.toSet()
        }
    }

    // Place the present so that the frontier grows with as little as possible.
    // The present must be placed in the frontier
    private fun placePresent(
        current: Set<Pos>,
        frontier: Set<Pos>,
        present: Int,
        maxSize: Pair<Int, Int>
    ): List<Set<Pos>> {
        val allPositions = frontier.flatMap { frontierPos ->
            val presentRotations = allVariants[present]
            // Get all present placements for this position in the frontier.
            val allPlacementsAtOneFrontierPosition = presentRotations.flatMap { presentRotation ->
                // Get all possible placements for the current rotation
                val possiblePlacements = presentRotation.mapNotNull { presentOffset ->
                    // Adjust the coordinates of the present so that the coordinate we want to place
                    // at the frontier becomes (0,0)
                    val rebasedPresent = presentRotation.map { Pos(it.x - presentOffset.x, it.y - presentOffset.y) }
                    // place the present at the selected frontier
                    val presentPosition = rebasedPresent.map { Pos(it.x + frontierPos.x, it.y + frontierPos.y) }
                    if (presentPosition.all {
                            it.x in 0..<maxSize.first // within x bounds
                                    && it.y in 0..<maxSize.second // within y bounds
                                    && it !in current // no overlap with already placed presents
                        }) {
                        presentPosition.toSet()
                    } else {
                        null // This position is not valid, skip it
                    }
                }
                possiblePlacements
            }
            allPlacementsAtOneFrontierPosition
        }.toSet()

        // we have all possible positions now, select only those that take up as much as possible
        // of the frontier. Assume that a piece that doesn't take up as much as it can of the
        // frontier is required to find a solution.
        if (allPositions.isEmpty()) {
            return listOf()
        }

        val bestPositions = allPositions.groupBy { it.intersect(frontier).size }.maxBy { it.key }
        return bestPositions.value
    }

    /**
     * Do a basic quick check if a region have a chance of fitting all presents by
     * checking if perfectly packing all presents without any spaces at all fits
     * within the region. If the perfect case doesn't work the real case will
     * definitely not work either.
     */
    private fun isImpossible(region: Pair<Pair<Int, Int>, List<Int>>): Boolean {
        val presentSizes = shapes.map { it.count('#') }
        val (x, y) = region.first
        val theoreticalMinSize = presentSizes.zip(region.second)
            .sumOf { (presentSize, numPresents) ->
                presentSize * numPresents
            }
        return theoreticalMinSize > x * y
    }

    /**
     * Each shape is a 3x3 grid with a few empty holes. Check if the region is big enough
     * to put each present in their own 3x3 grid without any packing.
     */
    private fun isTriviallyPossible(region: Pair<Pair<Int, Int>, List<Int>>): Boolean {
        val presents = region.second.sum()
        val (x, y) = region.first
        return presents * 9 <= x * y
    }

    /**
     * DFS version for placing presents, used in the complicated case when packing is needed
     * for the presents to fit.
     */
    private fun dfs(
        current: Set<Pos>,
        frontier: Set<Pos>,
        remainingShapes: List<Int>,
        maxSize: Pair<Int, Int>
    ): Boolean {
        if (remainingShapes.all { it == 0 }) {
            return true
        }
        remainingShapes.withIndex().filter { it.value != 0 }.forEach { (shape, numLeft) ->
            val possiblePlacements = placePresent(current, frontier, shape, maxSize)
            possiblePlacements.forEach { next ->
                val nextRemainingShapes = remainingShapes.toMutableList().apply { this[shape] = numLeft - 1 }
                val nextArea = current + next
                val nextFrontier = nextFrontier(current, frontier, maxSize, next)
                val result = dfs(nextArea, nextFrontier, nextRemainingShapes, maxSize)
                if (result) {
                    return true
                }
            }
        }
        return false
    }

    /**
     * Find the next frontier after toPlace has been placed. It's the old frontier
     * with toPlace subtracted and all valid neighbours of the toPlace pice added.
     */
    private fun nextFrontier(
        current: Set<Pos>,
        frontier: Set<Pos>,
        maxSize: Pair<Int, Int>,
        toPlace: Set<Pos>
    ): Set<Pos> {
        val newPart = toPlace.flatMap {
            it.allNeighbours().filter { pos ->
                pos !in current && pos !in toPlace && pos !in frontier &&
                        pos.x in 0..<maxSize.first && pos.y in 0..<maxSize.second

            }
        }
        return frontier - toPlace + newPart
    }

    /**
     * First filter out all theoretically impossible regions, then check if the
     * region is large enough to fit all presents without any packing. Only do
     * packing for the remaining regions. In the real input there are no regions
     * like this. It's only in the example input that this is needed.
     */
    fun solvePart1(): Int {
        return regions.count { region ->
            if (isImpossible(region)) {
                return@count false
            } else if (isTriviallyPossible(region)) {
                return@count true
            }
            dfs(setOf(), setOf(Pos(0, 0)), region.second, region.first)
        }
    }
}