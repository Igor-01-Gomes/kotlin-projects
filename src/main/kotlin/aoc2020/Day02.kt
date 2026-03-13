package aoc2020

import java.io.File

// Advent of Code 2020 - Day 02
object Day02 {

    data class Entry(
        val a: Int,
        val b: Int,
        val ch: Char,
        val password: String
    )

    fun readInput(): List<Entry> =
        File("src/main/resources/aoc2020/day02.txt")
            .readLines()
            .asSequence()
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .map(::parseLine)
            .toList()

    private fun parseLine(line: String): Entry {
        val parts = line.split(" ")
        val rangePart = parts[0]
        val charPart = parts[1]
        val password = parts[2]

        val (minStr, maxStr) = rangePart.split("-")
        val ch = charPart[0]

        return Entry(
            a = minStr.toInt(),
            b = maxStr.toInt(),
            ch = ch,
            password = password
        )
    }

    fun partA(entries: List<Entry>): Int =
        entries.count { e ->
            val occurrences = e.password.count { it == e.ch }
            occurrences in e.a..e.b
        }

    fun partB(entries: List<Entry>): Int =
        entries.count { e ->
            val pos1 = e.a - 1
            val pos2 = e.b - 1
            val match1 = pos1 in e.password.indices && e.password[pos1] == e.ch
            val match2 = pos2 in e.password.indices && e.password[pos2] == e.ch
            match1 xor match2
        }
}