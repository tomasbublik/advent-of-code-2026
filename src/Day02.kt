fun main() {

    val colorPositions = mapOf(
        'r' to 0,
        'o' to 1,
        'y' to 2,
        'g' to 3,
        'b' to 4,
        'v' to 5,
    )

    fun part1(input: List<String>): Int {
        var distance: Int = 0
        for (line in input) {
            distance = 0
            // Extract list of characters from the line
            val chars = line.toCharArray().toList()
            var position = 'r'
            print("Vzdálenosti pro řádku $line: ")
            for (ch in chars) {
                distance += getDistanceToTheNextColor(ch, position, colorPositions)
                print("${getDistanceToTheNextColor(ch, position, colorPositions)} ")
                position = ch
            }
            println("Celková vzdálenost je: $distance")
        }
        return distance
    }

    fun part2(input: List<String>): Int {
        var distance: Int = 0
        for (line in input) {
            distance = 0
            var position = 'r'
            print("Maximální vzdálenost pro řádku $line: ")
            // Nyní to trochu otočímš, pro každé písmenko z line spočítám vzdálenost od aktuální pozice a vyberu to písmenko, které jí má největší
            val remainingColors = line.toMutableList()
            while (remainingColors.isNotEmpty()) {
                val nextColor = remainingColors.maxByOrNull { getDistanceToTheNextColor(it, position, colorPositions) } ?: position
                remainingColors.remove(nextColor)
                print("$nextColor = ${getDistanceToTheNextColor(nextColor, position, colorPositions)} ")
                distance += getDistanceToTheNextColor(nextColor, position, colorPositions)
                position = nextColor
            }
            println("Celková vzdálenost je: $distance")
        }
        return distance
    }

    // Add the example from the puzzle to src/Day02_test.txt, then enable
    // these checks with the expected answers from the puzzle:
    val testInput = readInput("Day02_test")
    check(part1(testInput) == 23)
    check(part2(testInput) == 103)

    // Read the input from the `src/Day02.txt` file.
    val input = readInput("Day02")
    if (input.all { it.isBlank() }) {
        println("Day 2 is ready. Add your puzzle input to src/Day02.txt and implement part1/part2.")
        return
    }

    part1(input).println()
    part2(input).println()
}

fun getDistanceToTheNextColor(ch: Char, position: Char, colorPositions: Map<Char, Int>): Int {
    val pos1 = colorPositions[position] ?: 0
    val pos2 = colorPositions[ch] ?: 0
    val size = colorPositions.size
    val distance = (pos2 - pos1 + size) % size
    return if (distance == 0) size else distance
}
