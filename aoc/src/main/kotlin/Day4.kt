import java.nio.file.Files
import kotlin.io.path.Path

fun main() {

    val paperField = Files.readAllLines(Path("input.txt")).map {
        it.toCharArray().toMutableList()
    }.toMutableList()

    var totalRemovedPapers = 0
    var removedThisRound = 0
    do {
        val paperPositions = mutableSetOf<Pos>()
        paperField.forEachIndexed { rowIndex, row ->
            row.forEachIndexed { colIndex, col ->
                if (col == '@') {
                    paperPositions += Pos(rowIndex, colIndex)
                }
            }
        }

        val removablePositions = paperPositions.filter { pos ->
            var blockedSpots = 0
            //up
            if (paperField.getOrNull(pos.row - 1)?.getOrNull(pos.col) == '@') {
                blockedSpots++
            }

            //up right
            if (paperField.getOrNull(pos.row - 1)?.getOrNull(pos.col + 1) == '@') {
                blockedSpots++
            }

            //right
            if (paperField.getOrNull(pos.row)?.getOrNull(pos.col + 1) == '@') {
                blockedSpots++
            }

            //bottom right
            if (paperField.getOrNull(pos.row + 1)?.getOrNull(pos.col + 1) == '@') {
                blockedSpots++
            }

            //bottom
            if (paperField.getOrNull(pos.row + 1)?.getOrNull(pos.col) == '@') {
                blockedSpots++
            }

            //bottom left
            if (paperField.getOrNull(pos.row + 1)?.getOrNull(pos.col - 1) == '@') {
                blockedSpots++
            }

            //left
            if (paperField.getOrNull(pos.row)?.getOrNull(pos.col - 1) == '@') {
                blockedSpots++
            }

            //up left
            if (paperField.getOrNull(pos.row - 1)?.getOrNull(pos.col - 1) == '@') {
                blockedSpots++
            }

            blockedSpots < 4
        }
        removedThisRound = removablePositions.size
        totalRemovedPapers += removedThisRound

        removablePositions.forEach {
            paperField[it.row][it.col] = '.'
        }

    } while (removedThisRound > 0)
    println(totalRemovedPapers)
}

data class Pos(val row: Int, val col: Int)
