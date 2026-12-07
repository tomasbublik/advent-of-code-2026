typealias TreeMap = List<List<Boolean>>

/**
 * Splits the input into maps separated by blank lines and converts each one
 * into a 2D grid of booleans: `map[row][col]` is true when there is a tree
 * (`#`) at that position.
 */
fun parseTreeMaps(input: List<String>): List<TreeMap> {
    val maps = mutableListOf<TreeMap>()
    var current = mutableListOf<List<Boolean>>()
    for (line in input) {
        if (line.isBlank()) {
            if (current.isNotEmpty()) maps += current
            current = mutableListOf()
        } else {
            current += line.map { it == '#' }
        }
    }
    if (current.isNotEmpty()) maps += current
    return maps
}

/** Verifies that the calculated result for each map matches the expected values. */
fun check(actual: List<Int>, expected: List<Int>) {
    kotlin.check(actual == expected) {
        "Expected $expected, but got $actual"
    }
}

fun main() {
    fun part1(input: List<String>): List<Int> {
        val maps = parseTreeMaps(input)
        maps.forEachIndexed { i, map ->
            println("Map ${i + 1}: ${map.size} rows x ${map.first().size} columns, ${map.sumOf { row -> row.count { it } }} trees")
        }

        val squareCounts = maps.map { map ->
            val height = map.size
            val width = map.first().size
            var squareCount = 0

            for (r in 0 until height) {
                for (c in 0 until width) {
                    if (!map[r][c]) continue

                    var d = 1
                    while (r + d < height && c + d < width) {
                        if (map[r][c + d] && map[r + d][c] && map[r + d][c + d]) {
                            squareCount++
                        }
                        d++
                    }
                }
            }

            squareCount
        }
        return squareCounts
    }

    fun part2(input: List<String>): List<Int> {
        val maps = parseTreeMaps(input)
        maps.forEachIndexed { i, map ->
            println("Map ${i + 1}: ${map.size} rows x ${map.first().size} columns, ${map.sumOf { row -> row.count { it } }} trees")
        }

        val squareCounts = maps.map { map ->
            val height = map.size
            val width = map.first().size
            val trees = buildList {
                map.forEachIndexed { r, row ->
                    row.forEachIndexed { c, hasTree ->
                        if (hasTree) add(r to c)
                    }
                }
            }

            var squareCount = 0
            for (aIndex in trees.indices) {
                val (r, c) = trees[aIndex]
                for (bIndex in trees.indices) {
                    if (aIndex == bIndex) continue

                    val (bR, bC) = trees[bIndex]
                    val dr = bR - r
                    val dc = bC - c

                    val cR = r + dr + dc
                    val cC = c + dc - dr
                    val dR = r + dc
                    val dC = c - dr

                    if (cR !in 0 until height || cC !in 0 until width ||
                        dR !in 0 until height || dC !in 0 until width
                    ) {
                        continue
                    }

                    if (map[cR][cC] && map[dR][dC]) squareCount++
                }
            }

            squareCount / 4
        }
        return squareCounts
    }

    // Add the example from the puzzle to src/Day03_test.txt, then enable
    // these checks with the expected answers from the puzzle:
    val testInput = readInput("Day03_test")
    check(part1(testInput), listOf(1, 1, 1, 1, 2, 2, 2, 2, 5, 30))
    println("end of test part 1")
    val testInput2 = readInput("Day03_test2")
    check(part2(testInput2) == listOf(1, 1, 1, 1, 6, 6, 5, 196))

    // Read the input from the `src/Day03.txt` file.
    val input = readInput("Day03")
    if (input.all { it.isBlank() }) {
        println("Day 3 is ready. Add your puzzle input to src/Day03.txt and implement part1/part2.")
        return
    }

    part1(input).println()
    part2(input).println()
}
