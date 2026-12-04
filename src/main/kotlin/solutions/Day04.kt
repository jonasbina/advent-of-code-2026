package com.jonasbina.solutions

import com.jonasbina.utils.Day
import com.jonasbina.utils.InputUtils
import com.jonasbina.utils.Inputs
import com.jonasbina.utils.testPrintln

fun main() {
    val input = InputUtils.getDayInputText(4)
    val testInput = InputUtils.getTestInputText(4)
    val inputs = Inputs(input, testInput)
    Day04(inputs).run(correctResultPart1 = 16, correctResultPart2 = 16)
}

class Day04(
    override val inputs: Inputs
) : Day(inputs) {

    override fun part1(test: Boolean): Any {
        val input = if (test) inputs.testInput else inputs.input
        var sum = 0
        input.inputLines.forEach { barcode ->
            for (i in 1..barcode.length) {
                val currentSequence = barcode.take(i).toMutableList()
                val without = barcode.drop(i)
                var matches = true
                for (index in without.indices) {
                    val c = without[index]
                    val indexInSequence = index % currentSequence.size
                    val c2 = currentSequence[indexInSequence]
                    if (c2 == '?') {
                        currentSequence[indexInSequence] = c
                    } else {
                        if (c != '?' && c != c2) {
                            matches = false
                            break
                        }
                    }
                }
                if (matches) {
                    testPrintln(currentSequence, test)
                    sum += i
                    break
                }
            }
        }
        return sum
    }

    override fun part2(test: Boolean): Any {
        val input = if (test) inputs.testInput else inputs.input
        var sum = 0
        val barcode = input.inputLines.joinToString("")
        for (i in 1..barcode.length) {
            val currentSequence = barcode.take(i).toMutableList()
            val without = barcode.drop(i)
            var matches = true
            for (index in without.indices) {
                val c = without[index]
                val indexInSequence = index % currentSequence.size
                val c2 = currentSequence[indexInSequence]
                if (c2 == '?') {
                    currentSequence[indexInSequence] = c
                } else {
                    if (c != '?' && c != c2) {
                        matches = false
                        break
                    }
                }
            }
            if (matches) {
                testPrintln(currentSequence, test)
                sum += i
                break
            }
        }
        return sum
    }
}