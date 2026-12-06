package day05

import common.Checks.c
import common.Input.{loadInput, loadTestInput}

import scala.annotation.tailrec

object Day05:
  def main(args: Array[String]): Unit =
    val input = loadInput(5)
    val testInput = loadTestInput(5)

    c(part1(testInput), 4268)
    println(s"Part 1: ${part1(input)}")

    c(part2(testInput), 35332647)
    println(s"Part 2: ${part2(input)}")

  def part1(input: String): Int = {
    val buttons = input.split(" ").toList.map(_.trim).map(parseButton)
    simulate(buttons, Set(0), 3).sum
  }

  def part2(input: String): Int =
    val buttons = input.split(" ").toList.map(_.trim).map(parseButton)

    var numbers = Set(0)

    while true do
      val newNumbers = numbers.flatMap(n => buttons.map(b => b.applyTo(n))).filter(_ < 10000)

      if newNumbers == numbers then
        return newNumbers.sum

      numbers = newNumbers

    throw Exception("not converged")

  @tailrec
  def simulate(buttons: List[Button], numbers: Set[Int], remainingSteps: Int): Set[Int] =
    if remainingSteps == 0 then
      return numbers
    val newNumbers = numbers.flatMap(n => buttons.map(b => b.applyTo(n)))
    simulate(buttons, newNumbers, remainingSteps - 1)

  def parseButton(string: String): Button = {
    string match
      case "[oct]" => Button.Oct
      case "[bksp]" => Button.Backspace
      case s"[*$a]" => Button.Multiply(a.toInt)
      case s"[/$a]" => Button.Divide(a.toInt)
      case s"[$a->$b]" => Button.Replace(a.head, b.head)
      case s"[$a]" => Button.Append(a.toInt)
  }

  enum Button:
    case Append(number: Int)
    case Multiply(number: Int)
    case Divide(number: Int)
    case Replace(toReplace: Char, replaceWith: Char)
    case Oct
    case Backspace

    def applyTo(currentNumber: Int): Int = this match
      case Append(n) => s"${currentNumber.toString}$n".toInt
      case Multiply(n) => currentNumber * n
      case Divide(n) => currentNumber / n
      case Replace(toReplace, replaceWith) => currentNumber.toString.replace(toReplace, replaceWith).toInt
      case Oct => currentNumber.toOctalString.toInt
      case Backspace if currentNumber < 10 => 0
      case Backspace => currentNumber.toString.dropRight(1).toInt