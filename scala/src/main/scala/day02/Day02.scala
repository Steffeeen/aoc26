package day02

import common.Checks.c
import common.Input.{loadInput, loadTestInput}

import scala.collection.mutable

object Day02:
  def main(args: Array[String]): Unit =
    val input = loadInput(2)
    val testInput = loadTestInput(2)

    c(part1(testInput), 16)
    c(part1("roygbv"), 11)
    c(part1("vbgyor"), 30)
    c(part1("vvvvvv"), 35)
    println(s"Part 1: ${part1(input)}")

    // c(part2(testInput), 0)
    c(part2("rybryb"), 32)
    c(part2("vrvbvg"), 33)
    c(part2("groovyyoyo"), 55)
    c(part2("roygbvroygbvroygbv"), 103)

    println(s"Part 2: ${part2(input)}")

  val ORDER: List[Char] = List('r', 'o', 'y', 'g', 'b', 'v')

  def part1(input: String): Int =
    totalDistance(input)

  def part2(input: String): Int =
    val counts = mutable.Map.empty[Char, Int].withDefaultValue(0)

    for c <- input.trim do
      counts(c) += 1

    var current = 'r'
    var rearranged = ""
    while counts.nonEmpty do {
      val maxDistance = counts.maxBy((c, _) => distance(current, c))
      rearranged += s"${maxDistance._1}".repeat(maxDistance._2)
      current = maxDistance._1
      counts.remove(maxDistance._1)
    }

    totalDistance(rearranged)

  def totalDistance(input: String): Int =
    s"r$input".trim.toList.sliding(2).map {
      case List(from, to) => distance(from, to)
    }.sum

  def distance(from: Char, to: Char): Int =
    val fromIndex = ORDER.indexOf(from)
    require(fromIndex >= 0, s"${from} not >= 0")
    val toIndex = ORDER.indexOf(to)
    require(toIndex >= 0, s"${to} not >= 0")

    if fromIndex == toIndex then
      ORDER.length
    else if fromIndex < toIndex then
      toIndex - fromIndex
    else
      ORDER.length - fromIndex + toIndex
