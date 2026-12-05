package day03

import common.Checks.c
import common.Input.{loadInput, loadTestInput}

object Day03:
  def main(args: Array[String]): Unit =
    val input = loadInput(3)
    val testInput = loadTestInput(3)

    c(part1(
      """
        |#...#
        |.....
        |.....
        |.....
        |#...#""".stripMargin), 1)
    c(part1(
      """
        |.#..#
        |.....
        |.....
        |.#..#
        |.....""".stripMargin), 1)
    c(part1(
      """
        |.....
        |.....
        |.##..
        |.##..
        |.....""".stripMargin), 1)
    c(part1(
      """
        |#.###
        |.##.#
        |##.##
        |.#.#.
        |.##.#""".stripMargin), 1)
    c(part1(
      """
        |#..#
        |.##.
        |.##.
        |#..#""".stripMargin), 2)
    c(part1(
      """
        |#...#
        |.....
        |..#.#
        |.....
        |#.#.#""".stripMargin), 2)
    c(part1(
      """
        |#...#..
        |.......
        |..#...#
        |.......
        |#...#..
        |.......
        |..#...#""".stripMargin), 2)
    c(part1(
      """
        |.##..
        |.##.#
        |.....
        |#.##.
        |..##.""".stripMargin), 2)
    c(part1(
      """
        |#.#.#
        |.....
        |#.#.#
        |.....
        |#.#.#""".stripMargin), 5)
    c(part1(
      """
        |#####
        |#####
        |#####
        |#####
        |#####""".stripMargin), 30)

    // c(part1(testInput), 0)
    println(s"Part 1: ${part1(input)}")

    c(part2(
      """
        |#...#
        |.....
        |.....
        |.....
        |#...#""".stripMargin), 1)
    c(part2(
      """
        |.#...
        |....#
        |.....
        |#....
        |...#.""".stripMargin), 1)
    c(part2(
      """
        |..#..
        |.....
        |#...#
        |.....
        |..#..""".stripMargin), 1)
    c(part2(
      """
        |....#..
        |.......
        |#......
        |.......
        |......#
        |.......
        |..#....""".stripMargin), 1)
    c(part2(
      """
        |#..#..#
        |.......
        |.......
        |#..#..#
        |.......
        |.......
        |#..#..#""".stripMargin), 6)
    c(part2(
      """
        |..#....
        |....#..
        |.#....#
        |...#...
        |#....#.
        |..#....
        |....#..""".stripMargin), 6)
    c(part2(
      """
        |#.###
        |.##.#
        |##.##
        |.#.#.
        |.##.#""".stripMargin), 5)
    c(part2(
      """
        |#######
        |#######
        |#######
        |#######
        |#######
        |#######
        |#######""".stripMargin), 196)

    // c(part2(testInput), 0)
    println(s"Part 2: ${part2(input)}")

  def part1(input: String): Int =
    val grid = input.trim.linesIterator.map(_.toArray).toArray
    countSquares(grid, diagonal = false)

  def part2(input: String): Int =
    val grid = input.trim.linesIterator.map(_.toArray).toArray
    countSquares(grid, diagonal = true)

  def countSquares(grid: Array[Array[Char]], diagonal: Boolean): Int =
    var count = 0
    for y <- grid.indices do {
      val row = grid(y)
      for x <- grid(0).indices if row(x) == '#' do {
        val c = countNormalSquares(grid, x, y)
        count += c
        if diagonal then
          val c2 = countDiagonalSquares(grid, x, y)
          count += c2
      }
    }
    count

  def countNormalSquares(grid: Array[Array[Char]], x: Int, y: Int): Int =
    val maxX = grid(0).length
    val maxY = grid.length

    var count = 0

    for offset <- 1 until Math.min(maxX - x, maxY - y) do
      if grid(y + offset)(x) == '#' && grid(y)(x + offset) == '#' && grid(y + offset)(x + offset) == '#' then
        count += 1

    count

  def countDiagonalSquares(grid: Array[Array[Char]], x: Int , y: Int): Int =
    val maxX = grid(0).length
    val maxY = grid.length

    var count = 0

    for yOffset <- 1 until maxY - y do
      for xOffset <- 1 until maxX - x do
        if grid(y + yOffset)(x + xOffset) == '#' then
          val pos1 = (x - yOffset, y + xOffset)
          val pos2 = (pos1._1 + xOffset, pos1._2 + yOffset)
            if grid.is(pos1, '#') && grid.is(pos2, '#') then {
              count += 1
            }

    count

  extension (grid: Array[Array[Char]])
    def is(pos: (Int, Int), c: Char): Boolean =
      val (x, y) = pos
      if !grid.indices.contains(y) then return false
      if !grid(0).indices.contains(x) then return false
      grid(y)(x) == c
