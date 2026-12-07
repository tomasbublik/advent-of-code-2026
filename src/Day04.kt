/**
 * Splits the input into puzzles separated by commas. Each puzzle is a list
 * of barcodes, one per line. An input without commas is a single puzzle.
 */
fun parseBarcodePuzzles(input: List<String>): List<List<String>> =
    input.joinToString("\n")
        .split(',')
        .map { puzzle -> puzzle.lines().map { it.trim() }.filter { it.isNotEmpty() } }
        .filter { it.isNotEmpty() }

/**
 * Returns the fewest instructions that reproduce the barcode: the smallest
 * period `p` where no two positions with the same `i % p` hold different
 * known colors.
 */
fun minInstructions(barcode: String): Int {
    for (p in 1..barcode.length) {
        val colors = CharArray(p) { '?' }
        val fits = barcode.withIndex().all { (i, color) ->
            if (color == '?') return@all true
            val slot = i % p
            if (colors[slot] == '?') colors[slot] = color
            colors[slot] == color
        }
        if (fits) return p
    }
    return barcode.length
}

fun main() {
    fun part1(input: List<String>): List<Int> {
        val puzzles = parseBarcodePuzzles(input)
        return puzzles.map { barcodes -> barcodes.sumOf { minInstructions(it) } }
    }

    fun part2(input: List<String>): List<Int> {
        val puzzles = parseBarcodePuzzles(input)
        return puzzles.map { barcodes -> minInstructions(barcodes.joinToString("")) }
    }

    // Add the example from the puzzle to src/Day04_test.txt, then enable
    // these checks with the expected answers from the puzzle:
    val testInput = readInput("Day04_test")
    check(part1(testInput), listOf(3, 2, 5, 4, 1, 1))
    val testInput2 = readInput("Day04_test2")
    check(part2(testInput2), listOf(16))

    // Read the input from the `src/Day04.txt` file.
    val input = readInput("Day04")
    if (input.all { it.isBlank() }) {
        println("Day 4 is ready. Add your puzzle input to src/Day04.txt and implement part1/part2.")
        return
    }

    part1(input).println()
    part2(input).println()
}
