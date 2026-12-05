package com.drinkscabinet.aoc2026

import com.drinkscabinet.Utils
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import kotlin.math.abs


class Day4KtTest {

    private val testData = """rgbrgbrgbr
?rv
o??v???y
??bg?v??
??b?????
???"""

    private val testData2 = """rro??
?g
?g???
??r?????
??g?
??
yy?v?o
???v
b?g??
?y??v?or
????r?o
??
?????
?r??v?r"""


    // Get the year and day from the class
    private val realData = Utils.input(this)


    @Test
    fun testPart1() {
        assertEquals(16, this.part1(testData))
        // 8333 too high
        assertEquals(8142, this.part1(realData))
    }

    @Test
    fun testPart2() {
        assertEquals(16, this.part2(testData2))
        // 28046 too high
        assertEquals(1799, this.part2(realData))
    }

    private fun part1(data: String): Int {
        return data.lines().sumOf{ instructions(it) }
    }

    private fun part2(data: String): Int {
        val allInOne = data.lines().joinToString(separator = "")
        return part1(allInOne)
    }

    private fun instructions(s: String) : Int {
        val qs = s.count { it == '?'}
        if(qs >= s.length-1 ) return 1
        for(l in 1 .. s.length) {
            if(dealLength(l, s)) {
                println("$s - $l")
                return l
            }
        }
        throw RuntimeException("should not happen")
    }

    private fun dealLength(l: Int, s: String): Boolean {
        val buckets = mutableMapOf<Int, Char>()
        for(i in s.indices) {
            if(s[i] == '?') continue
            val b = i%l
            // either first one, or match, or not match
            if(!buckets.containsKey(b)) {
                buckets[b] = s[i]
            }
            else {
                if(buckets[b] != s[i]) {
                    return false
                }
            }
        }
        return true
    }




}