package aoc2020

import java.io.File

// Advent of Code 2020 - Day 06
object Day06 {

    fun readInput(): List<List<String>> {
        val lines = File("src/main/resources/aoc2020/day06.txt").readLines()

        val groups = mutableListOf<MutableList<String>>()
        var current = mutableListOf<String>()

        for (line in lines) {
            val trimmed = line.trim()
            if (trimmed.isEmpty()) {
                if (current.isNotEmpty()) {
                    groups.add(current)
                    current = mutableListOf()
                }
            } else {
                current.add(trimmed)
            }
        }

        if (current.isNotEmpty()) groups.add(current)

        return groups
    }

    fun partA(groups: List<List<String>>): Int =
        groups.sumOf { group ->
            group.asSequence()
                .flatMap { it.asSequence() }
                .toSet()
                .size
        }

    fun partB(groups: List<List<String>>): Int =
        groups.sumOf { group ->
            if (group.isEmpty()) return@sumOf 0
            group
                .map { it.toSet() }
                .reduce { acc, person -> acc intersect person }
                .size
        }
}