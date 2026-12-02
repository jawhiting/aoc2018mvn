package com.drinkscabinet.aoc2025

import com.drinkscabinet.Utils
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import kotlin.math.abs


class Day11KtTest {

    private val testData = """aaa: you hhh
you: bbb ccc
bbb: ddd eee
ccc: ddd eee fff
ddd: ggg
eee: out
fff: out
ggg: out
hhh: ccc fff iii
iii: out"""

    private val testData2 = """svr: aaa bbb
aaa: fft
fft: ccc
bbb: tty
tty: ccc
ccc: ddd eee
ddd: hub
hub: fff
eee: dac
dac: fff
fff: ggg hhh
ggg: out
hhh: out"""


    // Get the year and day from the class
    private val realData = Utils.input(this)


    @Test
    fun testPart1() {
        assertEquals(5, this.part1(testData))
        assertEquals(466, this.part1(realData))
    }

    @Test
    fun testPart2() {
        assertEquals(2, this.part2(testData2))
        assertEquals(549705036748518, this.part2(realData))
    }

    data class Node(val name: String, val children: Set<String>, val parents: MutableSet<String>)

    private fun parseNodes(data: String) : Map<String, Node> {
        val nodes = data.lines().map { parse(it) }.associateBy { it.name }.toMutableMap()
        // create empty out node
        nodes["out"] = Node("out", mutableSetOf(), mutableSetOf())

        // populate parents
        for(node in nodes.values) {
            for(child in node.children) {
                // create node if it doesn't exist
                if(!nodes.containsKey(child)) {
                    println("Missing node $child")
                }
                if(nodes.contains(child)) {
                    nodes[child]!!.parents.add(node.name)
                }
            }
        }
        return nodes
    }

    private fun part1(data: String): Long {
        val nodes = parseNodes(data)
        return pathsBetween("you", "out", nodes)
    }

    private fun part2(data: String): Long {
        val nodes = parseNodes(data)
        val p1 = pathsBetween("svr", "fft", nodes)
        println("From svr to fft is $p1")
        val p2 = pathsBetween("fft", "dac", nodes)
        println("From fft to dac is $p2")
        val p3 = pathsBetween("dac", "out", nodes)
        println("From dac to out is $p3")

        return p1 * p2 * p3
    }

    private fun waysToGetTo(name: String, nodes: Map<String, Node>, counts: MutableMap<String, Long>) : Long {
        if(counts.containsKey(name)) {return counts[name]!!}
        val node = nodes.getValue(name)
        var ways : Long
        if(node.parents.isEmpty()) {
            ways = 0
        }
        else {
            ways = node.parents.sumOf { waysToGetTo(it, nodes, counts) }
        }
        counts[name] = ways
        return ways
    }

    private fun pathsBetween(start: String, target: String, nodes: Map<String, Node>) : Long {
        val counts = mutableMapOf<String, Long>()
        counts[start] = 1
        return waysToGetTo(target, nodes, counts)
    }

    private fun parse(line: String) : Node {
        val name = line.substringBefore(':')
        val children = line.substringAfter(':').split(' ').filter { it.isNotEmpty() }.toSet()
        return Node(name, children, mutableSetOf())
    }

}