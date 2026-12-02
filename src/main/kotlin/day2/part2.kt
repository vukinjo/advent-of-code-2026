package com.mvukic.aoc.day2

import com.mvukic.aoc.linesForDay

private const val COLORS = "roygbv"

private fun step(from: Int, to: Int) = Math.floorMod(to - from, COLORS.length).let { if (it == 0) COLORS.length else it }

fun greedyDistance(program: String): Long {
    val counts = IntArray(COLORS.length)
    for (c in program.trim()) counts[COLORS.indexOf(c)]++
    var position = 0
    var total = 0L
    repeat(counts.sum()) {
        val next = counts.indices.filter { counts[it] > 0 }.maxBy { step(position, it) }
        counts[next]--
        total += step(position, next)
        position = next
    }
    return total
}

fun main() {
    val program = linesForDay(2).joinToString("")
    println("Result: ${greedyDistance(program)}")
}
