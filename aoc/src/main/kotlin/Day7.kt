import java.nio.file.Files
import kotlin.io.path.Path

fun main() {
    val lines = Files.readAllLines(Path("input.txt"))
        .map { it.toCharArray().toMutableList() }

        var timelines = lines.first().map { 0L }.toMutableList()

        lines.forEachIndexed { rowIndex, row  ->
            val nextRow = lines.getOrNull(rowIndex + 1)
            val previousRow = lines.getOrNull(rowIndex - 1)
            (row.indices).forEach { colIndex ->
                val char = row[colIndex]
                if(char == 'S') {
                    nextRow?.set(colIndex, '|')
                    timelines[colIndex] = 1L
                }
                if(previousRow?.get(colIndex) == '|') {
                    val currTimelineValue = timelines[colIndex]
                    if(char == '^') {
                        if(colIndex-1 >= 0) {
                            row[colIndex-1] = '|'
                            timelines[colIndex-1] += currTimelineValue
                        }
                        if(colIndex + 1 <= row.lastIndex) {
                            row[colIndex+1] = '|'
                            timelines[colIndex+1] += currTimelineValue
                        }
                        timelines[colIndex]=0L
                    }else {
                        row[colIndex] = '|'
                    }
                }

            }
            println(row.joinToString(separator = "") + "     timelines ${timelines.sum()} \t   $timelines")
        }
    println(timelines.sum())
}


fun part1() {
    val lines = Files.readAllLines(Path("input.txt"))
        .map { it.toCharArray().toMutableList() }

    var sum = 0
    lines.forEachIndexed { rowIndex, row  ->
        val nextRow = lines.getOrNull(rowIndex + 1)
        val previousRow = lines.getOrNull(rowIndex - 1)
        var beamSplittedIndexes = mutableSetOf<Int>()
        (row.indices).forEach { colIndex ->
            val char = row[colIndex]
            if(char == 'S') {
                nextRow?.set(colIndex, '|')
            }
            if(previousRow?.get(colIndex) == '|') {
                if(char == '^') {
                    beamSplittedIndexes.add(colIndex)
                    if(colIndex-1 >= 0) {
                        row[colIndex-1] = '|'
                        /*if(previousRow[colIndex-1] != '|') {
                            beamSplittedIndexes.add(colIndex-1)

                        }*/
                    }
                    if(colIndex + 1 <= row.lastIndex) {
                        row[colIndex+1] = '|'
                        /*if(previousRow[colIndex+1] != '|') {
                            beamSplittedIndexes.add(colIndex+1)
                        }*/

                    }
                }else {
                    row[colIndex] = '|'
                }
            }

        }
        sum += beamSplittedIndexes.size
        println(row.joinToString(separator = "") + "     splitted: ${beamSplittedIndexes.size}, total $sum")
    }
    println(sum)
}
