package aoc2020

import java.io.File

// Advent of Code 2020 - Day 01
object Day01 {

    fun readInput(): List<Int> =
        File("src/main/resources/aoc2020/day01.txt")
            .readLines()
            .filter { it.isNotBlank() }
            .map { it.trim().toInt() }

    fun partA(nums: List<Int>): Int {
        val seen = HashSet<Int>()
        for (n in nums) {
            val need = 2020 - n
            if (need in seen) return n * need
            seen.add(n)
        }
        error("No pair found")
    }

    fun partB(nums: List<Int>): Int {
        val set = nums.toHashSet()
        for (i in nums.indices) {
            for (j in i + 1 until nums.size) {
                val a = nums[i]
                val b = nums[j]
                val c = 2020 - a - b
                if (c in set) return a * b * c
            }
        }
        error("No triple found")
    }
}