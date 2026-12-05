#!/usr/bin/env python3
import argparse
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parent
SCALA_SOURCE = ROOT / "scala/src/main/scala"
KOTLIN_SOURCE = ROOT / "kotlin/src/main/kotlin"

SCALA = '''package day{nn}

import common.Checks.c
import common.Input.{{loadInput, loadTestInput}}

object Day{nn}:
  def main(args: Array[String]): Unit =
    val input = loadInput({day})
    val testInput = loadTestInput({day})

    // c(part1(testInput), 0)
    println(s"Part 1: ${{part1(input)}}")

    // c(part2(testInput), 0)
    println(s"Part 2: ${{part2(input)}}")

  def part1(input: String): Int = 0 // TODO

  def part2(input: String): Int = 0 // TODO
'''

KOTLIN = '''package day{nn}

import common.Checks.c
import common.Input.loadInput
import common.Input.loadTestInput

fun main() {{
    val input = loadInput({day})
    val testInput = loadTestInput({day})

    // c(part1(testInput), 0)
    println("Part 1: ${{part1(input)}}")

    // c(part2(testInput), 0)
    println("Part 2: ${{part2(input)}}")
}}

fun part1(input: String): Int = 0 // TODO

fun part2(input: String): Int = 0 // TODO
'''


def main():
    parser = argparse.ArgumentParser(description="Scaffold an Advent of Code day without overwriting files.")
    parser.add_argument("day", nargs="?", type=int, help="day number (default: after the latest scaffolded day)")
    parser.add_argument("--lang", choices=("scala", "kotlin", "both"), default="scala")
    args = parser.parse_args()

    day = args.day
    if day is None:
        existing = [
            int(match[1])
            for source in (SCALA_SOURCE, KOTLIN_SOURCE)
            for path in source.glob("day??")
            if path.is_dir() and (match := re.fullmatch(r"day([0-9]{2})", path.name))
        ]
        day = max(existing, default=0) + 1
    if not 1 <= day <= 25:
        parser.error("day must be between 1 and 25")

    nn = f"{day:02d}"
    files = {
        ROOT / "inputs" / f"day{nn}.txt": "",
        ROOT / "examples" / f"day{nn}.txt": "",
    }
    if args.lang in ("scala", "both"):
        files[SCALA_SOURCE / f"day{nn}" / f"Day{nn}.scala"] = SCALA.format(day=day, nn=nn)
    if args.lang in ("kotlin", "both"):
        files[KOTLIN_SOURCE / f"day{nn}" / f"Day{nn}.kt"] = KOTLIN.format(day=day, nn=nn)

    for path, contents in files.items():
        path.parent.mkdir(parents=True, exist_ok=True)
        try:
            with path.open("x", encoding="utf-8") as file:
                file.write(contents)
            print(f"Created {path.relative_to(ROOT)}")
        except FileExistsError:
            print(f"Kept    {path.relative_to(ROOT)}")


if __name__ == "__main__":
    main()
