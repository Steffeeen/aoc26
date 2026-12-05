package day01

import common.Checks.c
import common.Input.{loadInput, loadTestInput}

object Day01:
  def main(args: Array[String]): Unit =
    val input = loadInput(1)
    val testInput = loadTestInput(1)

    c(part1(testInput), 0)
    println(s"Part 1: ${part1(input)}")

    // c(part2(testInput), 0)
    println(s"Part 2: ${part2(input)}")

  def part1(input: String): Int = 0 // TODO

  def part2(input: String): Int = 0 // TODO
