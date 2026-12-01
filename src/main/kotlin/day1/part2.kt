package com.mvukic.aoc.day1

import com.mvukic.aoc.linesForDay

fun main() {
    val lines = linesForDay(1).map { it.toInt() }
    val occurrences = lines.groupingBy { it }.eachCount().entries
        .sortedByDescending { it.value }
        .reversed()
        .take(3)


    for ((key, value) in occurrences) {
        println("$key -> $value")
    }

    val result = occurrences.map { it.key }
        .reduce(Int::times)

    println("Result: $result")
}
