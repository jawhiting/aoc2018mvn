package com.drinkscabinet.aoc2026

import com.drinkscabinet.Utils
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import kotlin.math.abs


class Day1KtTest {

    private val testData = """57
57
55
57
76
78
57
45
43
78
43
76
43
78
57
45
57
76
43
43
76"""



    // Get the year and day from the class
    private val realData = Utils.input(this)


    @Test
    fun testPart1() {
        assertEquals(186276, this.part1(testData))
        assertEquals(145344468, this.part1(realData))
    }

    @Test
    fun testPart2() {
        assertEquals(193050, this.part2(testData))
        assertEquals(11290448, this.part2(realData))
    }

    private fun part1(data: String): Int {
        val freq = data.lines().map { Integer.parseInt(it) }.groupingBy { it }.eachCount()
        val top3 = freq.entries.sortedByDescending { it.value }.map { it.key }.take(3)
        return top3.reduce { acc, i -> acc * i }
    }

    private fun part2(data: String): Int {
        val freq = data.lines().map { Integer.parseInt(it) }.groupingBy { it }.eachCount()
        val top3 = freq.entries.sortedBy { it.value }.map { it.key }.take(3)
        return top3.reduce { acc, i -> acc * i }
    }


}