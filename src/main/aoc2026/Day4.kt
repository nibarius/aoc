package aoc2026

class Day4(input: List<String>) {
    private val barcodes = input

    fun solvePart1(): Int {
        return barcodes.sumOf(::findMinInstructionsNeeded)
    }

    /**
     * Find minimum instructions needed by testing each prefix starting
     * from the shortest and see if it can be repeated for the full
     * length of the barcode.
     */
    private fun findMinInstructionsNeeded(barcode: String): Int {
        for (i in barcode.indices) {
            val candidate = barcode.take(i + 1)
            if (canBeRepeated(candidate.toCharArray(), barcode)) {
                return candidate.length
            }
        }
        return -1
    }

    /**
     * Check if the prefix can be repeated to match the full string. The first time
     * a ? mark in the prefix must match a given character in the full string it
     * is locked in to that value and need to keep that value in all future repeats.
     */
    private fun canBeRepeated(prefix: CharArray, full: String): Boolean {
        for (fullIndex in prefix.size..<full.length) {
            val prefixIndex = fullIndex % prefix.size
            when {
                full[fullIndex] == '?' -> continue
                prefix[prefixIndex] == full[fullIndex] -> continue
                prefix[prefixIndex] == '?' -> {
                    // Need to fix the current ? to the needed character
                    prefix[prefixIndex] = full[fullIndex]
                    continue
                }

                else -> return false
            }
        }
        return true
    }

    fun solvePart2(): Int {
        return findMinInstructionsNeeded(barcodes.joinToString(""))
    }
}