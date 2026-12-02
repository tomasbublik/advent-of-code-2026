import java.util.Map.entry

fun main() {

    fun part1(input: List<String>): Int {
        val occurrences = mutableMapOf<Int, Int>()
        // Structure to store 3 numbers + their occurrences
        for (number in input) {
            occurrences[number.toInt()] = occurrences.getOrDefault(number.toInt(), 0) + 1
        }

//        val top3 = occurrences.entries.sortedByDescending { it.value }.take(3).map { it.key }
        return occurrences.entries.sortedByDescending { it.value }.take(3).map { it.key }.reduce { a, b -> a * b }
    }

    fun part2(input: List<String>): Int {
        val occurrences = mutableMapOf<Int, Int>()
        // Structure to store 3 numbers + their occurrences
        for (number in input) {
            occurrences[number.toInt()] = occurrences.getOrDefault(number.toInt(), 0) + 1
        }

        val top3 = occurrences.entries.sortedBy { it.value }.take(3).map { it.key }
        return top3.reduce { a, b -> a * b }
    }

    // Add the example from the puzzle to src/Day01_test.txt, then enable
    // these checks with the expected answers from the puzzle:
    val testInput = readInput("Day01_test")
    check(part1(testInput) == 186276)
     check(part2(testInput) == 193050)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day01")
    if (input.all { it.isBlank() }) {
        println("Day 1 is ready. Add your puzzle input to src/Day01.txt and implement part1/part2.")
        return
    }

    part1(input).println()
    part2(input).println()
}
