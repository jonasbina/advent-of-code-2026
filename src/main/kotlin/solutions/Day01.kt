package com.jonasbina.solutions

import com.jonasbina.utils.Day
import com.jonasbina.utils.InputUtils
import com.jonasbina.utils.Inputs

fun main() {
    val input = InputUtils.getDayInputText(1)
    val testInput = InputUtils.getTestInputText(1)
    val inputs = Inputs(input, testInput)
    Day01(inputs).run(correctResultPart1 = 186276, correctResultPart2 = 193050)
}

class Day01(
    override val inputs:Inputs
): Day(inputs){
    
    override fun part1(test:Boolean): Any {
        val input = if(test) inputs.testInput else inputs.input
        val map = mutableMapOf<Int, Int>()
        input.inputLines.map { it.toInt() }.forEach {
            map[it] = map.getOrDefault(it, 0) + 1
        }
        var multiple = 1
        map.toList().sortedByDescending { it.second }.take(3).forEach { multiple*=it.first }
        return multiple
    }

    override fun part2(test:Boolean): Any {
        val input = if(test) inputs.testInput else inputs.input
        val map = mutableMapOf<Int, Int>()
        input.inputLines.map { it.toInt() }.forEach {
            map[it] = map.getOrDefault(it, 0) + 1
        }
        var multiple = 1
        map.toList().sortedBy { it.second }.take(3).forEach { multiple*=it.first }
        return multiple
    }
}