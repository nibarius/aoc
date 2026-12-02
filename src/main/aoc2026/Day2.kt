package aoc2026

class Day2(input: List<String>) {
    private val waypoints = "roygbv"
    private val program = input.first()
    private val distanceBetween = buildMap {
        val doubled = waypoints + waypoints
        for ((i, fromWaypoint) in waypoints.withIndex()) {
            val followingWaypoints = doubled.substring(i + 1, i + 1 + waypoints.length)
            for (toWaypoint in waypoints) {
                val distance = followingWaypoints.indexOf(toWaypoint) + 1
                this[fromWaypoint to toWaypoint] = distance
            }
        }
    }

    fun solvePart1(): Int {
        var traveled = 0
        var current = waypoints.first()
        program.forEach { next ->
            traveled += distanceBetween.getValue(Pair(current, next))
            current = next
        }
        return traveled
    }

    /**
     * Find which of the waypoints in 'to' is the furthest away from 'from'.
     * @return A pair where the first is the waypoint and the second is the distance
     */
    private fun findLongestDistance(from: Char, to: Set<Char>): Pair<Char, Int> {
        val longestDistance = distanceBetween.filterKeys { (f, t) -> f == from && t in to }
            .maxBy { it.value }
        return longestDistance.key.second to longestDistance.value
    }

    fun solvePart2(): Int {
        val maxLen = waypoints.length
        val occurrences = program.groupingBy { it }.eachCount()
        val remaining = occurrences.keys.toMutableSet()
        var current = waypoints.first()
        var traveled = 0
        while (remaining.isNotEmpty()) {
            val movingTo = findLongestDistance(current, remaining)
            val numRepeats = occurrences.getValue(movingTo.first)

            // First time moving to a new waypoint have a shorter length, then
            // moving from one waypoint to the same waypoint is always maxLen away
            traveled += movingTo.second + (numRepeats - 1) * maxLen

            remaining.remove(movingTo.first)
            current = movingTo.first
        }
        return traveled
    }
}
