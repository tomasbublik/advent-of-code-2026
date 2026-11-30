fun main() {
    fun part1(input: List<String>): Int {
        TODO("Implement Day 1, part 1")
    }

    fun part2(input: List<String>): Int {
        TODO("Implement Day 1, part 2")
    }

    // Add the example from the puzzle to src/Day01_test.txt, then enable
    // these checks with the expected answers from the puzzle:
    // val testInput = readInput("Day01_test")
    // check(part1(testInput) == ...)
    // check(part2(testInput) == ...)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day01")
    if (input.all { it.isBlank() }) {
        println("Day 1 is ready. Add your puzzle input to src/Day01.txt and implement part1/part2.")
        return
    }

    part1(input).println()
    part2(input).println()
}
