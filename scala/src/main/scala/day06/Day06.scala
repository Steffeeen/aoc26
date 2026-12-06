package day06

import common.Checks.c
import common.Input.{loadInput, loadTestInput}
import day06.Day06.GridTurnResult.{Correct, NotCorrect}

import scala.collection.mutable
import scala.util.boundary
import scala.util.boundary.break

object Day06:
  def main(args: Array[String]): Unit =
    val input = loadInput(6)
    val testInput = loadTestInput(6)

    c(part1(testInput), 6)
    println(s"Part 1: ${part1(input)}")

    require(part2(testInput, (11, 20), (10, 22), (12, 20), 7) == (12, 22))
    val part2Result = part2(input, (47, 30), (29, 59), (56, 35), 2026)
    println(s"Part 2: ${part2Result._1},${part2Result._2}")

  def part1(input: String): Int =
    val lights = parse(input)
    val graph = buildGraph(lights)

    val corners = graph.filter(_._2.size == 2)
    require(corners.size == 4)

    val Corners(firstCorner, adjacent1, adjacent2, opposite) = determineCorners(graph)

    val mid1 = adjacent1._2(adjacent1._2.length / 2)
    val pathFromAdjacent2ToOpposite = shortestPath(graph, adjacent2._1, opposite)
    val mid2 = pathFromAdjacent2ToOpposite(pathFromAdjacent2ToOpposite.length / 2)

    val midPath = shortestPath(graph, mid1, mid2)
    val mid = midPath(midPath.length / 2)

    mid

  def part2(input: String, id1Coords: (Int, Int), id2Coords: (Int, Int), id3Coords: (Int, Int), idToCheck: Int): (Int, Int) =
    val lights = parse(input)
    val graph = buildGraph(lights)

    val Corners(firstCorner, adjacent1, adjacent2, opposite) = determineCorners(graph)
    val gridSize = adjacent1._2.length
    val grid = Array.ofDim[Int](gridSize, gridSize)

    val adjacent2ToOppositePath = shortestPath(graph, adjacent2._1, opposite)

    for (row, y) <- grid.zipWithIndex do
      val pathForRow = shortestPath(graph, adjacent1._2(y), adjacent2ToOppositePath(y))
      for (e, x) <- pathForRow.zipWithIndex do
        row(x) = e

    val gridsToCheck = List(
      grid,
      rotateGrid(grid),
      rotateGrid(rotateGrid(grid)),
      rotateGrid(rotateGrid(rotateGrid(grid))),
      grid.transpose,
      grid.reverse,
      grid.map(_.reverse),
      grid.reverse.transpose.reverse
    )
    gridsToCheck.iterator.flatMap(gridToCheck => gridIsCorrectlyOriented(gridToCheck, id1Coords, id2Coords, id3Coords) match {
      case GridTurnResult.Correct(baseX, baseY) =>
        val (x, y) = findIndicesInGrid(gridToCheck, idToCheck)
        Some((baseX + x, baseY + y))
      case GridTurnResult.NotCorrect => None
    }
    ).next


  enum GridTurnResult:
    case Correct(baseX: Int, baseY: Int)
    case NotCorrect

  private def gridIsCorrectlyOriented(grid: Array[Array[Int]], id1Coords: (Int, Int), id2Coords: (Int, Int), id3Coords: (Int, Int)): GridTurnResult =
    val (id1X, id1Y) = findIndicesInGrid(grid, 1)

    val baseX = id1Coords._1 - id1X
    val baseY = id1Coords._2 - id1Y

    if !grid.lift(id2Coords._2 - baseY).flatMap(_.lift(id2Coords._1 - baseX)).contains(2) then
      return NotCorrect

    if !grid.lift(id3Coords._2 - baseY).flatMap(_.lift(id3Coords._1 - baseX)).contains(3) then
      return NotCorrect

    Correct(baseX, baseY)

  private def findIndicesInGrid(grid: Array[Array[Int]], id: Int): (Int, Int) =
    val y = grid.indexWhere(row => row.contains(id))
    require(y != -1)
    val x = grid(y).indexOf(id)
    (x, y)

  private def rotateGrid(grid: Array[Array[Int]]): Array[Array[Int]] =
    val newGrid = grid.transpose.map(_.reverse)
    newGrid

  private def buildGraph(lights: List[Light]): Map[Int, Set[Int]] = {
    val mutableGraph = mutable.Map.empty[Int, mutable.Set[Int]]

    for Light(id, connectedIds) <- lights do {
      mutableGraph.getOrElseUpdate(id, mutable.Set.empty).addAll(connectedIds)
      connectedIds.foreach(mutableGraph.getOrElseUpdate(_, mutable.Set.empty).add(id))
    }

    val graph = mutableGraph.toMap.view.mapValues(_.toSet).toMap
    graph
  }

  def shortestPath(graph: Map[Int, Set[Int]], from: Int, to: Int): List[Int] =
    val visited = mutable.Set.empty[Int]
    val queue = mutable.ArrayDeque(from)
    val parents = mutable.Map.empty[Int, Int]
    boundary:
      while queue.nonEmpty do
        val current = queue.removeHead()
        if current == to then
          break()

        val neighbors = graph(current).diff(visited)
        visited.addAll(neighbors)
        neighbors.foreach {
          parents(_) = current
        }
        queue.appendAll(neighbors)

    var current = to
    val path = mutable.ListBuffer(to)
    while current != from do
      val prev = parents(current)
      path.addOne(prev)
      current = prev

    path.toList.reverse


  case class Corners(first: Int, adjacent1: (Int, List[Int]), adjacent2: (Int, List[Int]), opposite: Int)

  def determineCorners(graph: Map[Int, Set[Int]]): Corners =
    val corners = graph.filter(_._2.size == 2)
    require(corners.size == 4)

    val firstCorner = corners.head._1
    val otherCorners = corners.toList.map(_._1).filter(_ != firstCorner)
    require(otherCorners.length == 3)
    val distances = otherCorners.map(c => (c, shortestPath(graph, firstCorner, c))).sortBy(_._2.length)
    val adjacent1 = distances.head
    val adjacent2 = distances(1)
    val opposite = distances.last
    require(adjacent1._2.length == adjacent2._2.length)
    require(adjacent1._2.length % 2 == 1)
    Corners(firstCorner, adjacent1, adjacent2, opposite._1)

  case class Light(id: Int, connectedIds: Set[Int])

  def parse(input: String): List[Light] =
    input.linesIterator.filterNot(_.isBlank).map {
      case s"$id-$connected" => Light(id.toInt, connected.split(",").map(_.toInt).toSet)
    }.toList
