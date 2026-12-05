package aoc2026

class Day5(input: List<String>) {
    private val buttons = input.first().split(" ").map { Button((it)) }

    private data class Button(private val str: String) {
        fun press(currentValue: Int) = when {
            str == "" -> currentValue
            str[2] == ']' -> currentValue * 10 + str[1].digitToInt()
            str[1] == '*' -> currentValue * str[2].digitToInt()
            str[1] == '/' -> currentValue / str[2].digitToInt()
            str[1] == 'o' -> currentValue.toString(8).toInt()
            str[1] == 'b' -> currentValue / 10
            str[2] == '-' -> currentValue.toString().replace(str[1], str[4]).toInt()
            else -> error("Unexpected button $str")
        }
    }

    private fun Int.press(button: Button): Int {
        return button.press(this)
    }

    fun solvePart1(): Int {
        val actions = buttons + Button("")
        return buildSet {
            actions.forEach { firstPress ->
                actions.forEach { secondPress ->
                    actions.forEach { thirdPress ->
                        0.press(firstPress)
                            .press(secondPress)
                            .press(thirdPress)
                            .also { add(it) }
                    }
                }
            }
        }.sum()
    }



    fun solvePart2(): Int {
        val toCheck = ArrayDeque<Int>()
        toCheck.add(0)
        val visited = mutableSetOf<Int>()
        while (toCheck.isNotEmpty()) {
            val current = toCheck.removeFirst()
            visited.add(current)
            buttons.forEach { button ->
                val next = button.press(current)
                if (next !in visited && next in 0..9999) {
                    toCheck.add(next)
                }
            }
        }
        return visited.sum()
    }
}