import java.nio.file.Files
import kotlin.io.path.Path

fun main2() {

    val lines = Files.readAllLines(Path("input.txt"))
    val ranges = lines.takeWhile { it.isNotBlank() }
        .map {
            val (a, b) = it.split("-")
            (a.toLong() ..b.toLong())
        }
    val ids = lines.drop(ranges.size +1)
        .map { it.toLong() }

    val filtered = ids.filter { currNumber ->
        ranges.any { currNumber in it }
    }
    println(filtered.size)
}

fun main() {

    val lines = Files.readAllLines(Path("input.txt"))
    val ranges = lines.takeWhile { it.isNotBlank() }
        .map {
            val (a, b) = it.split("-")
            (a.toLong() ..b.toLong())
        }.toMutableList()

    val processedRanges = mutableListOf<LongRange>()
    while(ranges.isNotEmpty()) {
        val currentRange = ranges.removeFirst()
        //current range intersects with processed ranges
        val intersections = processedRanges.filter { processedRange ->
            !(currentRange.last < processedRange.first || currentRange.first > processedRange.last)
        }
        if(intersections.isEmpty()) {
            processedRanges.add(currentRange)
        } else {
            var newStart = currentRange.first
            var newEnd = currentRange.last
            intersections.forEach { intersectingRange ->
                newStart = minOf(newStart, intersectingRange.first)
                newEnd = maxOf(newEnd, intersectingRange.last)
                processedRanges.remove(intersectingRange)
            }
            processedRanges.add(newStart..newEnd)
        }
    }
    processedRanges.sumOf {
        1 + it.last - it.first
    }
        .let { println(it) }


}

