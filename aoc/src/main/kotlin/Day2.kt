import java.nio.file.Files
import kotlin.io.path.Path

fun main() {
    Files.readString(Path("input.txt")).split(',')
        .fold(0L) { outerAcc, line ->
            val (lower, upper) = line.split('-')
                .map {
                    it.trim().toLong()
                }
            outerAcc + (lower..upper)
                .map {
                    it.toString()
                }
                .filter { it.length > 1 }
                .fold(0L) { acc, curr ->
                    var biggestNumber: Long = 0

                    /*val (left, right) = curr.take(curr.length / 2) to curr.substring(curr.length / 2)
                    if (left == right) {
                        biggestNumber = curr.toLong()
                    }*/
                    curr.forEachIndexed { index, char ->
                        val searchString = curr.substring(0..index)
                        if (curr.length % searchString.length != 0 || index >= curr.length / 2.0) return@forEachIndexed
                        val restString = curr.substring(index + 1)

                        if (
                            restString.chunked(searchString.length).all { it == searchString }
                            && searchString.toLong() > biggestNumber) {
                            biggestNumber = curr.toLong()
                        }
                    }


                    if (biggestNumber > 0) {
                        println(biggestNumber)
                    }
                    acc + biggestNumber
                }
        }.let { println(it) }

}
