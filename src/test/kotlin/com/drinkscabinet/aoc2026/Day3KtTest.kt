package com.drinkscabinet.aoc2026

import Delta
import com.drinkscabinet.Coord
import com.drinkscabinet.Utils
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import kotlin.math.abs


class Day3KtTest {

    private val testData = """#.#.#
.....
#.#.#
.....
#.#.#"""

    private val testData2 = """#.###
.##.#
##.##
.#.#.
.##.#"""

    private val testData3 = """.#...
....#
.....
#....
...#."""

    private val testData4 = """..#....
....#..
.#....#
...#...
#....#.
..#....
....#.."""

    private val testData5 = """#..#..#
.......
.......
#..#..#
.......
.......
#..#..#"""

    // Get the year and day from the class
    private val realData = Utils.input(this)


    @Test
    fun testPart1() {
        assertEquals(5, this.part1(testData))
        assertEquals(364, this.part1(realData))
    }

    @Test
    fun testPart2() {
        assertEquals(1, this.part2(testData3))
        assertEquals(6, this.part2(testData5))
        assertEquals(6, this.part2(testData4))
        assertEquals(5, this.part2(testData2))
        assertEquals(1594, this.part2(realData))
    }

    private fun part1(data: String): Int {
        val grid = GridString.parse(data)
        println(grid.toString(true))
        val width = grid.getXMax()
        var count = 0
        for(c in grid.getAll('#')) {

            for(size in 1..width-c.x) {


                if (grid[Coord(c.x, c.y + size)] == '#' && grid[Coord(c.x+size, c.y)] == '#' && grid[Coord(c.x+size, c.y+size)] == '#') {
                    ++count
                }
            }
        }
        return count
    }

    private fun part2(data: String): Int {
        val grid = GridString.parse(data)
        val grid2 = grid.copyOf()
        println(grid.toString(true))
        val width = grid.getXMax()
        var count = 0
        for(c in grid.getAll('#')) {
            for(size in 1..width) {
                for(offset in 0..width) {
                    val d = Coord(size, offset)
                    val c2 = c + d
                    val c3 = c2 + d.rotate90(1)
                    val c4 = c3 + d.rotate90(2)
                    if(grid[c2] == '#' && grid[c3] == '#' && grid[c4] == '#') {
                        ++count
//                        val ch = count.digitToChar()
//                        grid2[c] = count.digitToChar()
//                        grid2[c2] = count.digitToChar()
//                        grid2[c3] = count.digitToChar()
//                        grid2[c4] = count.digitToChar()
//                        val grid3 = grid.copyOf()
//                        grid3[c] = ch
//                        grid3[c2] = ch
//                        grid3[c3] = ch
//                        grid3[c4] = ch
//                        println(grid3.toString(true))
                    }
                }
            }
        }
//        println(grid2.toString(true))
        return count
    }


}