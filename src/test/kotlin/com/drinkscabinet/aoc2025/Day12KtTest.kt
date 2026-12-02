package com.drinkscabinet.aoc2025

import com.drinkscabinet.Utils
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import kotlin.math.abs


class Day12KtTest {

    private val testData = """36x35: 29 20 20 20 22 21
39x46: 24 38 30 41 27 34
43x46: 34 38 34 27 31 45
37x46: 45 48 39 52 30 47
41x45: 29 42 25 37 33 29"""



    // Get the year and day from the class
    private val realData = Utils.input(this)


    @Test
    fun testPart1() {
        assertEquals(4, this.part1(testData))
        assertEquals(1135, this.part1(realData))
    }

    @Test
    fun testPart2() {
        assertEquals(6, this.part2(testData))
        assertEquals(6558, this.part2(realData))
    }

    private fun part1(data: String): Int {
        var result = 0

        for( line in data.lines() ) {
            val nums = Utils.extractInts(line)
            val area = nums[0] * nums[1]
            var requiredArea = 0
            for(i in 2..nums.lastIndex) {
                requiredArea += nums[i] * 9
            }
            println("Required area is $requiredArea vs $area")
            if(area >= requiredArea) result++
        }

        return result
    }

    private fun part2(data: String): Int {
        var result = 0
        return result
    }
}