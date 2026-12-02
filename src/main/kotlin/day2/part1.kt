package com.mvukic.aoc.day2

import com.mvukic.aoc.linesForDay

private const val COLORS = "roygbv"

fun distance(program: String): Long {
    var position = 0
    var total = 0L
    for (c in program.trim()) {
        val target = COLORS.indexOf(c)
        require(target >= 0) { "Unknown color: $c" }
        val step = Math.floorMod(target - position, COLORS.length).let { if (it == 0) COLORS.length else it }
        total += step
        position = target
    }
    return total
}

fun main() {
    val program = linesForDay(2).joinToString("")
    println("Result: ${distance(program)}")
}
