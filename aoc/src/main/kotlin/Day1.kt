import java.nio.file.Files
import kotlin.io.path.Path
import kotlin.math.abs
import kotlin.math.floor

fun main() {
    val counter = Counter()
    /*    Files.readAllLines(Path("input.txt")).forEach { action ->
            val direction = action[0]
            var valueToAdd = action.drop(1).toInt()

            val limit = 99
            while (valueToAdd > limit) {
                if (direction == 'L') {
                    counter.addLeft(limit)
                } else {
                    counter.addRight(limit)
                }
                valueToAdd -= limit
                counter.printCurrent()
            }

            if (valueToAdd > 0) {
                if (direction == 'L') {
                    counter.addLeft(valueToAdd)
                } else {
                    counter.addRight(valueToAdd)
                }
                counter.printCurrent()
            }

        }
        println("clicks ${counter.counts}")*/


    Files.readAllLines(Path("input.txt"))
        .map { action ->
            val direction = action[0]
            Line(direction, action.drop(1).toInt())
        }
        .fold(State()) { oldState, action ->

            val overshoot = floor(action.value / 100.0).toInt() + oldState.count
            val rest = action.value % 100
            val intermediateValue = if (action.direction == 'L') {
                oldState.dialPos - rest
            } else {
                oldState.dialPos + rest
            }

            return@fold when {
                intermediateValue > 99 -> State(intermediateValue % 100, overshoot + 1)
                intermediateValue < 0 -> State(100 + intermediateValue, if(oldState.dialPos == 0) overshoot else overshoot + 1)
                intermediateValue == 0 -> State(intermediateValue, overshoot + 1)
                else -> State(intermediateValue, overshoot)
            }

        }.let(::println)
}

data class Line(val direction: Char, val value: Int)

data class State(
    val dialPos: Int = 50,
    val count: Int = 0,
)

class Counter() {
    var current = 50
    var counts = 0

    fun addRight(value: Int) {
        current += value
        println("intermediate value $current")
        if ((current) > 99) {
            println("count increase")
            counts++
            current = current - 100
        }

    }

    fun addLeft(value: Int) {
        current -= value
        println("intermediate value $current")
        if ((current) < 0) {
            println("count increase")
            counts++
        }
        if (current < 0) {
            current = 100 - abs(current)
        }
    }

    fun printCurrent() {
        println("Current : $current")
    }
}
