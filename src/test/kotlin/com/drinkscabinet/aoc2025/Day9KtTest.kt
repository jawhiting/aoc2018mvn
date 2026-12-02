package com.drinkscabinet.aoc2025

import GridString
import com.drinkscabinet.Coord
import com.drinkscabinet.Utils
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import kotlin.math.abs


class Day9KtTest {

    private val testData = """7,1
11,1
11,7
9,7
9,5
2,5
2,3
7,3"""



    // Get the year and day from the class
    private val realData = Utils.input(this)


    @Test
    fun testPart1() {
        assertEquals(50, this.part1(testData))
        assertEquals(4756718172, this.part1(realData))
    }

    @Test
    fun testPart2() {
        assertEquals(24, this.part2(testData))
        assertEquals(1665679194, this.part2(realData))
    }

    private fun part1(data: String): Long {
        val tiles = data.lines().map { Coord.parse(it) }.toList()
        var maxArea = 0L
        for(i in 0..tiles.lastIndex-1) {
            for(j in i+1..tiles.lastIndex) {
                val a = tiles[i]
                val b = tiles[j]
                // only odd diff
//                println("Testing $a vs $b")
//                if ((abs(a.x - b.x)  + abs(a.y - b.y)) %2L == 1L) {
                    val area = (abs(a.x - b.x)+1) * (abs(a.y - b.y)+1)
//                    println("Area is $area")
                    maxArea = maxOf(maxArea, area)
//                }
            }
        }
        return maxArea
    }

    private fun part2(data: String): Long {
        val tiles = data.lines().map { Coord.parse(it) }.toList()
        val compacted = compact(tiles)
//        val grid = GridString()
//        tiles.forEach { grid.set(it, '#') }
//        println(grid)
        val grid2 = GridString()
        compacted.forEach { grid2.set(it, '#') }
        println(grid2)
        // Now draw lines

        for(i in 0..<compacted.lastIndex) {
            val from = compacted[i]
            val to = compacted[i+1]
            draw(grid2, from,to, 'X')
        }
        // finish the join
        draw(grid2, compacted.last(), compacted.first(), 'X')
        println(grid2)
        fill(grid2, 'X')
        println(grid2)
        // Now do the pairs again
        var maxArea = 0L
        for(i in 0..tiles.lastIndex-1) {
            for(j in i+1..tiles.lastIndex) {
                val a = tiles[i]
                val b = tiles[j]
                val ac = compacted[i]
                val bc = compacted[j]
                // only odd diff
//                println("Testing $a vs $b")
                val area = (abs(a.x - b.x)+1) * (abs(a.y - b.y)+1)
//                println("Area is $area")
                // if its greater than current max, check compacted grid for insideness
                if (area > maxArea) {
                    if (contained(grid2, ac, bc)) {
                        maxArea = area
                        println("Found new max $area")
                    }
                }
            }
        }
        return maxArea
    }

    fun contained(g: GridString, ac: Coord, bc: Coord): Boolean {
        val xr = minOf(ac.x, bc.x)..maxOf(ac.x, bc.x)
        val yr = minOf(ac.y, bc.y)..maxOf(ac.y, bc.y)
        for (x in xr) {
            for (y in yr) {
                if (g.get(x,y) == '.') {
                    return false
                }
            }
        }
        return true
    }

    fun contained2(g: GridString, ac: Coord, bc: Coord): Boolean {
        val xr = minOf(ac.x, bc.x)..maxOf(ac.x, bc.x)
        val yr = minOf(ac.y, bc.y)..maxOf(ac.y, bc.y)
        val area = (abs(ac.x - bc.x)+1) * (abs(ac.y - bc.y)+1)

        val c = g.getAll().filter { it.key.x in xr && it.key.y in yr }.size.toLong()

        return c == area
    }

    fun draw(g: GridString, from: Coord, to: Coord, c: Char) {
        val dx = to.x - from.x
        val dy = to.y - from.y
        val steps = maxOf(abs(dx), abs(dy))
        val inc = Coord(dx / steps, dy / steps)
        for (i in 1..<steps) {
            g.set(from.move(inc, i), c)
        }
    }

    fun fill(g: GridString, c: Char) {
        for(y in g.getYRange()) {
            var inside = false
            for(x in g.getXRange()) {
                if ((g.get(x,y) == 'X' || g.get(x,y) == '#') && g.get(x+1, y) == '.') {
                    inside = !inside
                }
                if (inside && g.get(x,y) == '.') {
                    g.set(x,y,c)
                }
            }
        }
    }

    fun compact(tiles: List<Coord>) : List<Coord> {
        val xvals = tiles.map { it.x }.sorted().distinct().toList()
        val yvals = tiles.map { it.y }.sorted().distinct().toList()
        return tiles.map { Coord(xvals.indexOf(it.x), yvals.indexOf(it.y)) }.toList()
    }
}