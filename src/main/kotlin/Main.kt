package org.example

import aoc2020.Day01
import aoc2020.Day02
import aoc2020.Day06

fun main() {

    // DAY 1
    val nums = Day01.readInput()
    println("Day01 A: " + Day01.partA(nums))
    println("Day01 B: " + Day01.partB(nums))

    // DAY 2
    val entries = Day02.readInput()
    println("Day02 A: " + Day02.partA(entries))
    println("Day02 B: " + Day02.partB(entries))

    // DAY 6
    val groups = Day06.readInput()
    println("Day06 A: " + Day06.partA(groups))
    println("Day06 B: " + Day06.partB(groups))
}