package com.jonasbina.solutions

import com.jonasbina.utils.Day
import com.jonasbina.utils.InputUtils
import com.jonasbina.utils.Inputs
import com.jonasbina.utils.testPrintln

fun main() {
    val input = InputUtils.getDayInputText(2)
    val testInput = InputUtils.getTestInputText(2)
    val inputs = Inputs(input, testInput)
    Day02(inputs).run(correctResultPart1 = 16, correctResultPart2 = 32)
}

class Day02(
    override val inputs:Inputs
): Day(inputs){
    fun Char.distanceToWHYDOESNTITWORK(other: Char): Int {
        val order = "roygbv"
        val diff =  order.indexOf(other)-order.indexOf(this)
        return if (diff>0) diff else diff+order.length
    }
    fun Char.distanceTo(other: Char): Int {
        val order = "roygbvroygbv"
        return order.dropWhile { it!=this }.drop(1).indexOf(other)+1
    }
    override fun part1(test:Boolean): Any {
        val input = if(test) inputs.testInput else inputs.input
        var last = 'r'
        var sum = 0
        input.input.forEach {
            sum += last.distanceTo(it)
            last = it
        }
        return sum
    }

    override fun part2(test:Boolean): Any {
        val input = if(test) inputs.testInput else inputs.input
        val counted = input.input.groupingBy { it }.eachCount()
        var sum = 0
        val remaining = counted.toMutableMap()
        val done = mutableSetOf<Char>()
        var last = 'r'
        val order = "roygbvroygbv"
        //i know this isnt clean but i tried making it as fast as possible and it runs in 0ms and scales insanely well sooo
        repeat(counted.size){
            val nextOne = order.dropWhile { it!=last }.drop(1).take(6).reversed().first {it in remaining.keys && it !in done}
            done.add(nextOne)
            val dist = last.distanceTo(nextOne)
            last = nextOne
            sum += dist + (counted[nextOne]!!-1)*6
        }
        return sum
    }
}