# Advent of Code 2026

[Advent of Code 2026](https://adventofcode.com/2026) solutions in Kotlin by
[Tomáš Bublík](https://github.com/tomasbublik), based on the
[JetBrains Kotlin template](https://github.com/kotlin-hands-on/advent-of-code-kotlin-template).

## Setup

Open this directory as a Gradle project in IntelliJ IDEA and select **JDK 21**
for both the Project SDK and Gradle JVM. The Gradle wrapper is included;
Kotlin 2.2.21 and Gradle 9.2.1 match the upstream template.
The first Gradle run requires internet access to download dependencies.

For the command line on this Mac, the installed JDK can be selected with:

```sh
export JAVA_HOME="/opt/homebrew/opt/openjdk@21/libexec/openjdk.jdk/Contents/Home"
```

If Git has not been initialised yet, run this once in your terminal:

```sh
./setup-git.sh
```

This connects the existing GitHub repository and sets the identity **only for
this repository**:

```ini
[user]
    name = Tomáš Bublík
    email = tomas.bublik@gmail.com
```

The script preserves the working files, does not commit or push, and can be
run again. Git author identity and GitHub authentication are separate;
pushing requires access to the `tomasbublik` account.

## Day 1

- Puzzle: https://adventofcode.com/2026/day/1
- Solution: [`src/Day01.kt`](src/Day01.kt)
- Personal input: `src/Day01.txt`
- Example input: `src/Day01_test.txt`

Both input files are already present locally and are ignored by Git, following
the template. After a fresh clone, create them yourself. Keep puzzle inputs
out of the public repository.

Once the puzzle opens, paste your input, implement `part1` and `part2`, and
enable the example checks with the expected answers. Until then, running with
the empty input prints a setup message.

```sh
./gradlew build
./gradlew day01
```

In IntelliJ IDEA, you can also run `main` directly from `Day01.kt`.
For subsequent days, run `./create_day.sh`. It copies the highest existing
`src/DayNN.kt` to the next day, updates day references in the code and comments,
and creates empty `DayNN.txt` and `DayNN_test.txt` input files. For example,
after `Day03.kt` it creates the three files for Day 04; the next run creates
Day 05. Existing files are never overwritten. The copied solution logic and
expected answers are preserved, so adapt them to the new puzzle.
Run the new `main` from the IDE. The project also includes the template's
**Advent of Code** file template for IntelliJ IDEA.

## Publish a solution

Review the changes, then commit and push:

```sh
git diff
git add src/Day01.kt
git commit -m "Solve day 1"
git push
```

For the initial project commit, stage the project scaffold with `git add .`
first. The ignored input files will stay local.
