package day04

import common.Checks.c
import common.Input.{loadInput, loadTestInput}

import scala.util.boundary
import scala.util.boundary.break

object Day04:
  def main(args: Array[String]): Unit =
    val input = loadInput(4)
    val testInput = loadTestInput(4)

    c(part1(testInput), 16)
    println(s"Part 1: ${part1(input)}")

    c(part2(
      """
        |rro??
        |?g
        |?g???
        |??r?????
        |??g?
        |??
        |yy?v?o
        |???v
        |b?g??
        |?y??v?or
        |????r?o
        |??
        |?????
        |?r??v?r""".stripMargin), 16)
    println(s"Part 2: ${part2(input)}")

  def part1(input: String): Int =
    input.linesIterator.map(numberOfInstructions).sum

  def part2(input: String): Int = {
    val joined = input.linesIterator.mkString
    numberOfInstructions(joined)
  }

  val COLORS: List[Char] = List('r', 'o', 'y', 'g', 'b', 'v')

  def numberOfInstructions(barcode: String): Int = {
    var length = 1

    while length <= barcode.length do
      val partitions = barcode.grouped(length)
      val result = partitions.foldLeft[Option[String]](Some("?".repeat(length))) { (acc, p) =>
        acc match
          case Some(a) => union(a, ensureLength(p, length))
          case None => None
      }
      if result.isDefined then {
        return length
      }

      length += 1

    throw new Exception(s"for $barcode not found within barcode length")
  }

  def ensureLength(s: String, length: Int): String =
    s + "?".repeat(length - s.length)

  def union(a: String, b: String): Option[String] = boundary[Option[String]]:
    require(a.length == b.length)
    val result = a.zip(b).map { (c1, c2) =>
      unionChar(c1, c2).getOrElse(break(None))
    }
    Some(result.mkString)

  def unionChar(a: Char, b: Char): Option[Char] =
    (a, b) match
      case ('?', _) => Some(b)
      case (_, '?') => Some(a)
      case (a, b) if a == b => Some(a)
      case _ => None
