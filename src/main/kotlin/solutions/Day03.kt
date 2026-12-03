package com.jonasbina.solutions

import com.jonasbina.utils.Day
import com.jonasbina.utils.InputUtils
import com.jonasbina.utils.Inputs
import com.jonasbina.utils.Point2D
import java.awt.Point
import kotlin.math.abs

fun main() {
    val input = InputUtils.getDayInputText(3)
    val testInput = InputUtils.getTestInputText(3)
    val inputs = Inputs(input, testInput)
    Day03(inputs).run(correctResultPart1 = 30, correctResultPart2 = 6)
}

class Day03(
    override val inputs: Inputs
) : Day(inputs) {

    override fun part1(test: Boolean): Any {
        val input = if (test) inputs.testInput else inputs.input
        val trees = mutableSetOf<Point2D>()
        input.inputLines.forEachIndexed { y, line ->
            line.forEachIndexed { x, char ->
                if (char == '#') trees.add(Point2D(x, y))
            }
        }
        var sum = 0
        input.inputLines.forEachIndexed { y, line ->
            val thisLine = trees.filter { it.y == y }
            thisLine.forEachIndexed { i, point ->
                thisLine.take(i).forEach { point2 ->
                    if (trees.contains(
                            Point2D(
                                point2.x,
                                point2.y + point2.x - point.x
                            )
                        ) && trees.contains(Point2D(point.x, point2.y + point2.x - point.x))
                    ) {
                        sum++
                    }
                }
            }
        }
        return sum
    }

    override fun part2(test: Boolean): Any {
        val input = if (test) inputs.testInput else inputs.input
        val trees = mutableSetOf<Point2D>()
        input.inputLines.forEachIndexed { y, line ->
            line.forEachIndexed { x, char ->
                if (char == '#') trees.add(Point2D(x, y))
            }
        }
        val combinations = mutableSetOf<Set<Point2D>>()
        trees.forEach { tree ->
            (trees - tree).forEach { tree2 ->
                val distX = tree2.x - tree.x
                val distY = tree2.y - tree.y
                val points =
                    mutableSetOf(Point2D(tree.x - distY, tree.y + distX), Point2D(tree2.x - distY, tree2.y + distX))
                if (points.all { trees.contains(it) }) {
                    points.add(tree)
                    points.add(tree2)
                    combinations.add(points)
                }
            }
        }
        return combinations.size
    }
}