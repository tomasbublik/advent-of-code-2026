private val BUTTON_REGEX = Regex("""\[([^\]]+)]""")

/**
 * Turns one button label (the text between the brackets) into the operation
 * it performs on the displayed value.
 */
private fun parseButton(label: String): (Long) -> Long = when {
    label == "oct" -> { value -> value.toString(8).toLong() }
    label == "bksp" -> { value -> value / 10 }
    label.startsWith("*") -> label.drop(1).toLong().let { factor -> { value -> value * factor } }
    label.startsWith("/") -> label.drop(1).toLong().let { divisor -> { value -> value / divisor } }
    "->" in label -> {
        val from = label.substringBefore("->")
        val to = label.substringAfter("->")
        // Leading zeros left by a replacement disappear when parsed back.
        val replace: (Long) -> Long = { value -> value.toString().replace(from, to).toLong() }
        replace
    }
    // Appending to 0 replaces it, which parsing "0A" back to a number does for us.
    else -> { value -> (value.toString() + label).toLong() }
}

private fun parseButtons(input: List<String>): List<(Long) -> Long> =
    input.flatMap { line -> BUTTON_REGEX.findAll(line).map { parseButton(it.groupValues[1]) } }

/**
 * Returns every value reachable from 0 with at most [maxPresses] button
 * presses (any number of presses when null). A press that would push the
 * value above [maxValue] does nothing.
 */
private fun reachableValues(
    buttons: List<(Long) -> Long>,
    maxPresses: Int? = null,
    maxValue: Long = Long.MAX_VALUE,
): Set<Long> {
    val reached = mutableSetOf(0L)
    var frontier = setOf(0L)
    var presses = 0
    while (frontier.isNotEmpty() && (maxPresses == null || presses < maxPresses)) {
        // Only newly found values need expanding; older ones already were,
        // with more presses to spare.
        frontier = frontier.flatMap { value -> buttons.map { it(value) } }
            .filter { it <= maxValue && reached.add(it) }
            .toSet()
        presses++
    }
    return reached
}

fun main() {
    fun part1(input: List<String>): Long = reachableValues(parseButtons(input), maxPresses = 3).sum()

    // The screen shows at most four digits; a press that would exceed them is ignored.
    fun part2(input: List<String>): Long = reachableValues(parseButtons(input), maxValue = 9999).sum()

    val testInput = readInput("Day05_test")
    check(part1(testInput) == 4268L) { "Day 5 part 1 example: expected 4268, got ${part1(testInput)}" }
    check(part2(testInput) == 35332647L) { "Day 5 part 2 example: expected 35332647, got ${part2(testInput)}" }

    // Read the input from the `src/Day05.txt` file.
    val input = readInput("Day05")
    if (input.all { it.isBlank() }) {
        println("Day 5 is ready. Add your puzzle input to src/Day05.txt and implement part1/part2.")
        return
    }

    part1(input).println()
    part2(input).println()
}
