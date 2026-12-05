# Advent of Code 2026

Scala 3 by default, with Kotlin/JVM available for any day. The `scala` and
`kotlin` Gradle modules each depend on `common`, a Java module for input and
example checks. Open this directory as a Gradle project in IntelliJ (or reload
Gradle if it is already open) and enable the Scala plugin. The build uses a
JDK 17 toolchain; day generation needs Python 3.8 or newer.

## Start a day

Day 01 already exists in Scala; use `python3 generate_day.py 1 --lang kotlin`
if you want a Kotlin version too.

```sh
python3 generate_day.py 2                 # Scala
python3 generate_day.py 2 --lang kotlin   # Add Kotlin to the same day
python3 generate_day.py 3 --lang both     # Or scaffold both at once
python3 generate_day.py                   # Next day after the latest, in Scala
```

Edit `scala/src/main/scala/dayNN/DayNN.scala` or
`kotlin/src/main/kotlin/dayNN/DayNN.kt`.
Both languages share `inputs/dayNN.txt` (your personal puzzle input, ignored by
Git) and `examples/dayNN.txt` (also ignored), both at the project root. Add
the corresponding text from the puzzle page. The generator never overwrites
existing files. Input is read as-is, including whitespace and final newlines.
The generated solutions return `0` until you implement them.

## Run

Run the day's `main` directly in IntelliJ, with the **project root** (not the
module directory) as the working directory. Recreate any old run configurations
that still point to the former combined module. Run `./gradlew :scala:build`
or `./gradlew :kotlin:build` to build just one language and its dependencies.

## Check examples

Uncomment the `c(...)` calls in `main` and replace the placeholder `0`s with the
puzzle's expected answers. For example, in either language:

```scala
c(part1(testInput), 42)
```

`c(actual, expected)` checks `Int` and `Long` answers. On a mismatch it reports
both values and stops before printing that part's answer. If part 2 has a
different example, put it in `examples/day01_part2.txt` and use
`c(part2(loadTestInput(1, "part2")), 123)`.

These checks run during `main`, not `./gradlew test`. For separate automated
checks, put JUnit tests under `scala/src/test/scala` or `kotlin/src/test/kotlin`.
