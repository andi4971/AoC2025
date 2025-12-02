import java.nio.file.Files
import kotlin.io.path.Path
import kotlin.math.abs
import kotlin.math.floor

fun main() {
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

