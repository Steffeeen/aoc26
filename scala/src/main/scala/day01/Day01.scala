package day01

import common.Checks.c
import common.Input.{loadInput, loadTestInput}
import scala.collection.mutable

object Day01:
  def main(args: Array[String]): Unit =
    val input = loadInput(1)
    val testInput = loadTestInput(1)

    c(part1(testInput), 186276)
    println(s"Part 1: ${part1(input)}")

     c(part2(testInput), 193050)
    println(s"Part 2: ${part2(input)}")


  def part1(input: String): Int =
    val counts = count(input)
    val sorted = counts.sortBy(_._2).reverse
    sorted.take(3).map(_._1).map(_.toInt).product

  def part2(input: String): Int =
    val counts = count(input)
    val sorted = counts.sortBy(_._2)
    sorted.take(3).map(_._1).map(_.toInt).product

  def count(input: String): List[(String, Int)] =
    val lines = input.split ("\n")

    val counts = mutable.Map[String, Int] ()
    for (n <- lines) do {
      val prevCount = counts.getOrElseUpdate (n, 0)
      counts (n) = prevCount + 1
    }
    counts.toList
