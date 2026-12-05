package com.jonasbina.solutions

import com.jonasbina.utils.Day
import com.jonasbina.utils.InputUtils
import com.jonasbina.utils.Inputs
import com.jonasbina.utils.testPrintln

fun main() {
    val input = InputUtils.getDayInputText(5)
    val testInput = InputUtils.getTestInputText(5)
    val inputs = Inputs(input, testInput)
    Day05(inputs).run(correctResultPart1 = 4268, correctResultPart2 = 35332647)
}

class Day05(
    override val inputs: Inputs
) : Day(inputs) {
    //not the cleanest but it works in 32ms for part 2 so im counting it and i had like 1h for it
    override fun part1(test: Boolean): Any {
        val input = if (test) inputs.testInput else inputs.input
        val buttons = input.input.split(" ").map { it.toButton() }
        val rounds = 3
        var options = mutableMapOf(emptyList<Button>() to 0)
        val reached = mutableSetOf(0)
        repeat(rounds) {
            val newOpt = options.toMutableMap()
            options.forEach { option ->
                val startNumber = option.value
                val newOptions = buttons.mapNotNull {
                    val applied = startNumber.applyButton(it); if (applied != null) it to applied else null
                }
                val new = newOptions.filter { reached.add(it.second) }
                new.forEach { combo ->
                    newOpt[option.key+combo.first] = combo.second
                }
            }
            options=newOpt
        }
        return reached.sum()
    }

    override fun part2(test: Boolean): Any {
        val input = if (test) inputs.testInput else inputs.input
        val buttons = input.input.split(" ").map { it.toButton() }
        var options = mutableMapOf(emptyList<Button>() to 0)
        val reached = mutableSetOf(0)
        while(true) {
            val newOpt = options.toMutableMap()
            options.forEach { option ->
                val startNumber = option.value
                val newOptions = buttons.mapNotNull {
                    val applied = startNumber.applyButton(it); if (applied != null) it to applied else null
                }
                val new = newOptions.filter { it.second<10000 && reached.add(it.second) }
                new.forEach { combo ->
                    newOpt[option.key+combo.first] = combo.second
                }
            }
            if (options==newOpt) break
            options=newOpt
        }
        return reached.sum()
    }

    fun Int.applyButton(button: Button): Int? {
        if (button is Button.Append){
            return this*10+button.value
        }
        if (button is Button.Replace){
            return this.toString().replace(button.toReplace.toString(), button.with.toString()).toInt()
        }
        if (button is Button.Divide){
            if (this == 0) return null
            return this/button.value
        }
        if (button is Button.Multiply){
            if (this == 0) return null
            return this*button.value
        }
        if (button is Button.Octal){
            if (this == 0) return null
            return this.toString(8).toInt()
        }
        return null
    }

    fun String.toButton(): Button {
        when (this) {
            //i hope my muscle memory of kotlin ints only rounding down is correct
            "[bksp]" -> return Button.Divide(10)
            "[oct]" -> return Button.Octal
        }
        if (this.contains("->")) {
            val nums = this.removeSurrounding("[", "]").split("->").map { it.toInt() }
            return Button.Replace(nums[0], nums[1])
        }
        if (this.contains("/")) {
            return Button.Divide(this.removeSurrounding("[/", "]").toInt())
        }
        if (this.contains("*")) {
            return Button.Multiply(this.removeSurrounding("[*", "]").toInt())
        }
        return Button.Append(this.removeSurrounding("[", "]").toInt())
    }

    sealed interface Button {
//        data object Backspace : Button
        data object Octal : Button
        data class Replace(val toReplace: Int, val with: Int) : Button
        data class Append(val value: Int) : Button
        data class Divide(val value: Int) : Button
        data class Multiply(val value: Int) : Button
    }
}