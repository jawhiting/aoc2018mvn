package com.drinkscabinet.aoc2026

import com.drinkscabinet.Utils
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import kotlin.math.abs


class Day2KtTest {

    private val testData = mapOf("obbvb" to 16, "roygbv" to 11, "vbgyor" to 30, "vvvvvv" to 35)
    private val testData2 = mapOf("rybryb" to 32)


    // Get the year and day from the class
    private val realData = Utils.input(this)


    @Test
    fun testPart1() {
        testData.entries.forEach {assertEquals(it.value, this.part1(it.key))}
        assertEquals(3400, this.part1(realData))
    }

    @Test
    fun testPart2() {
        testData2.entries.forEach {assertEquals(it.value, this.part2(it.key))}
        assertEquals(5599, this.part2(realData))
    }

    private fun part1(data: String): Int {
        val dist = distances()
        val d2 = "r$data"
//        d2.zipWithNext().forEach {
//            println(it)
//            println(dist.get(it.first + "" + it.second))
//        }
        return d2.zipWithNext().sumOf { dist[it.first + "" + it.second]!! }
    }

    private fun part2(data: String): Int {
        val dist = distances()
        val counts = data.groupingBy { it }.eachCount()
        println(counts)
        val x = "roygbvroygbv"
        val order = listOf('r', 'v', 'b', 'g', 'y', 'o')
        var result = 0
        var current = 'r'
        for(c in order) {
            if(counts.containsKey(c)) {
                // transition to first
                result += dist[current + "" + c]!!
                result += 6 * (counts[c]!!-1)
                // now 6 * (count-1)
                current = c
            }
        }
        return result
    }

    private fun distances(): Map<String, Int> {
        val result = mutableMapOf<String, Int>()
        val cols = "roygbvroygbv"
        for(i in 0..5) {
            for(j in 1..6) {
                val c1 = cols[i]
                val c2 = cols[i+j]
                result[c1 + "" + c2] = j
            }
        }
        println(result)
        return result
    }



}