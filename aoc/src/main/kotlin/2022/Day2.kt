package `2022`

import `2022`.RPS.Paper
import `2022`.RPS.Rock
import `2022`.RPS.Scissors
import java.nio.file.Files
import kotlin.io.path.Path

fun main() {

   //Files.readAllLines(Path("input.txt")).sumOf { line ->
   //    val (a, b) = line.split(" ")

   //    val enemy = toRPS(a.first())
   //    val end = toEnd(b.first())

   //    //calcScore(game)
   //}
   //    .let { println(it) }
}

fun calcScore(game: Pair<RPS, RPS>): Int {
    val shapePoints = when(game.first) {
        RPS.Rock -> 1
        RPS.Paper -> 2
        RPS.Scissors -> 3
    }

    val gameScore = when {
        game.first == game.second -> 3
        game.first == Rock && game.second == RPS.Scissors -> 6
        game.first == RPS.Paper && game.second == RPS.Rock -> 6
        game.first == RPS.Scissors && game.second == RPS.Paper -> 6
        else -> 0
    }

    return shapePoints + gameScore
}

enum class RPS {
    Rock,
    Paper,
    Scissors,
}

fun toRPS(char: Char): RPS {
    return when(char) {
        'A', 'X' -> Rock
        'B', 'Y' -> Paper
        'C', 'Z' -> Scissors
        else -> throw Exception("Unknown char $char")
    }
}
//fun toEnd(char: Char): End {
//    return when(char) {
//        'X' -> End.Lose
//        'Y' -> End.Draw
//        'Z' -> End.Win
//    }
//}

enum class End {
    Win,
    Draw,
    Lose
}
