package org.example

import java.nio.file.Files
import kotlin.io.path.Path


data class OperatorPos(
    val c: Char,
    val idx: Int
)

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {

    val lines = Files.readAllLines(Path("input.txt"))

    val numbers = lines.dropLast(1)
    val operatorSections = lines.last()
        .mapIndexedNotNull { idx, c -> if (c != ' ') return@mapIndexedNotNull OperatorPos(c, idx) else null }

    operatorSections.mapIndexed { idx, section ->
        val nextIndex = operatorSections.getOrNull(idx + 1)?.idx?.minus(1) ?: (lines.map { it.length }.max())

        val numberSS = numbers.map { outer -> (section.idx..nextIndex).map { inner -> outer.getOrElse(inner) { ' ' } } }

        val verticals = (numberSS.first().lastIndex downTo 0).map { rtlIdx ->
            numberSS.map { it[rtlIdx] }.filter { it != ' ' }.joinToString("")
        }.filter { it.isNotBlank() }

        verticals.map { it.toLong() }
            .fold(if (section.c == '*') 1L else 0) { a, b ->
                when (section.c) {
                    '*' -> a * b
                    '+' -> a + b
                    else -> throw Error("Invalid operator ${section.c}")
                }
            }
    }.sum()
        .let(::println)

}
