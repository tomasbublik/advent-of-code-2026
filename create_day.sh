#!/bin/bash
# Create the next Advent of Code day from the latest Kotlin source file.
#
# Usage:
#   ./create_day.sh
#   /path/to/advent-of-code-2026/create_day.sh
#
# Run without arguments. The script locates src/ relative to its own directory,
# so it also works when called from another working directory. Requires Bash
# and sed with extended regular expression support (sed -E), available on
# macOS and Linux. Run it directly or with bash, rather than with sh.
#
# Behaviour:
#   - Find the numerically highest src/DayNN.kt, using exactly two digits.
#   - Copy it to the next day and create empty personal and example inputs.
#     For example, Day03.kt produces Day04.kt, Day04.txt and Day04_test.txt.
#   - Update DayNN/dayNN names, Day N/day N text and Advent of Code puzzle
#     URLs throughout the copied Kotlin file, including comments and strings.
#     Stale references to earlier days are updated as well.
#   - Leave the original files unchanged and refuse to overwrite any target.
#
# Limitations:
#   - The next day depends on existing files, not the current date. Every
#     successful run advances one day, even when run repeatedly on the same day.
#   - At least one src/DayNN.kt must exist. Other filename formats are ignored,
#     and the script cannot advance beyond Day99.kt.
#   - Replacements are text-based, not Kotlin-aware. All matching day references
#     are changed, including any intentional references to previous puzzles.
#     Other ways of writing a day number are not updated.
#   - Solution logic and expected test answers are copied unchanged; adapt them
#     to the new puzzle yourself. Previous input data is never copied.
#   - The script does not download puzzles or inputs, update Gradle tasks, run
#     the solution, or perform any Git operations.
#
set -euo pipefail
set -C

if (( $# != 0 )); then
    printf 'Usage: %s\n' "$0" >&2
    exit 1
fi

script_dir="$(CDPATH= cd -- "$(dirname -- "${BASH_SOURCE[0]}")" && pwd)"
src_dir="$script_dir/src"
latest_file=''
latest_number=0

for file in "$src_dir"/Day[0-9][0-9].kt; do
    [[ -f "$file" ]] || continue
    day="${file##*/}"
    day="${day#Day}"
    day="${day%.kt}"
    number=$((10#$day))

    if [[ -z "$latest_file" ]] || (( number > latest_number )); then
        latest_file="$file"
        latest_number=$number
    fi
done

if [[ -z "$latest_file" ]]; then
    printf 'No DayNN.kt template found in %s\n' "$src_dir" >&2
    exit 1
fi

next_number=$((latest_number + 1))
if (( next_number > 99 )); then
    printf 'Cannot create another two-digit day after Day99.kt.\n' >&2
    exit 1
fi
printf -v next_day '%02d' "$next_number"

code_file="$src_dir/Day${next_day}.kt"
input_file="$src_dir/Day${next_day}.txt"
test_file="$src_dir/Day${next_day}_test.txt"

for file in "$code_file" "$input_file" "$test_file"; do
    if [[ -e "$file" || -L "$file" ]]; then
        printf 'File already exists; nothing created: %s\n' "$file" >&2
        exit 1
    fi
done

# Normalise all day references, including stale references to earlier days.
# Keep unrelated numbers, such as puzzle logic and expected answers, intact.
sed -E \
    -e "s/([Dd]ay)[0-9]+/\1${next_day}/g" \
    -e "s/([Dd]ay[[:blank:]]+)[0-9]+/\1${next_number}/g" \
    -e "s|(adventofcode\\.com/[0-9]{4}/day/)[0-9]+|\1${next_number}|g" \
    "$latest_file" > "$code_file"

# Each puzzle has its own input; do not copy the previous day's data.
: > "$input_file"
: > "$test_file"

printf 'Created from %s:\n' "${latest_file##*/}"
printf '  src/Day%s.kt\n  src/Day%s.txt\n  src/Day%s_test.txt\n' \
    "$next_day" "$next_day" "$next_day"
