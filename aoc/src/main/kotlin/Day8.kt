import java.nio.file.Files
import kotlin.io.path.Path
import kotlin.math.pow
import kotlin.math.sqrt

fun main() {
    val junctionBoxes = Files.readAllLines(Path("input.txt"))
        .map { line ->
            line.split(',').map { s -> s.toInt() }
                .let { JunctionBox(it[0], it[1], it[2]) }
        }.toMutableSet()
    val circuits = mutableListOf<MutableSet<JunctionBox>>()



    val processedConnections = mutableSetOf<Set<JunctionBox>>()
    var counter = 0
    var previousConnection:  Pair<JunctionBox, Pair<JunctionBox, Double>>? = null
    while(true) {

        val closestConnection = calculateDistances(junctionBoxes, processedConnections).firstOrNull()
        if(closestConnection == null || (circuits.size==1 && circuits.first().size == junctionBoxes.size)) {
            println(previousConnection)
            println(previousConnection!!.first.x * previousConnection.second.first.x)
            break
        }else {
            previousConnection = closestConnection
        }
        counter++
        val a = closestConnection.first
        val b = closestConnection.second.first
        processedConnections += setOf(a, b)

        println("processing count $counter, max circuit ${circuits.sumOf { it.size }}  $a and $b")
        val circuitOfA = circuits.firstOrNull { a in it }
        val circuitOfB = circuits.firstOrNull { b in it }
        when {
            circuitOfA == null && circuitOfB == null -> {
                circuits.add(mutableSetOf(a, b))
            }

            circuitOfA != null && circuitOfB == null -> {
                circuitOfA.add(b)
            }

            circuitOfB != null && circuitOfA == null -> {
                circuitOfB.add(a)
            }

            circuitOfA != null && circuitOfB != null && circuitOfA != circuitOfB -> {
                val mergedCircuit = circuitOfA + circuitOfB
                circuits.remove(circuitOfA)
                circuits.remove(circuitOfB)
                circuits.add(mergedCircuit.toMutableSet())
            }
        }
    }
    /*circuits.forEach {
        println(it)
    }
    circuits.sortedByDescending { it.size }
        .take(3)
        .map { it.size }
        .fold(1) { acc, i -> acc*i }
        .let { println(it) }*/


}


fun calculateDistances(junctionBoxes: Set<JunctionBox>, excludedConnections: Set<Set<JunctionBox>>):  List<Pair<JunctionBox, Pair<JunctionBox, Double>>> {
    //cache.clear()
    return junctionBoxes.fold(mutableMapOf<JunctionBox, Pair<JunctionBox, Double>>()) { acc, box ->
        val otherBoxes = junctionBoxes - box
        val minBox = otherBoxes
            .filter { setOf(box, it) !in excludedConnections }
            .map { otherBox ->
            otherBox to euclideanDistance(box, otherBox)
        }.minByOrNull { it.second }

        minBox?.let {
            acc[box] = minBox
        }
        acc
    }.toList()
        /*.distinctBy {
               it.second.second
           }*/
        .sortedBy { it.second.second }
}

data class JunctionBox(val x: Int, val y: Int, val z: Int)

val cache = mutableMapOf<Set<JunctionBox>, Double>()

fun euclideanDistance(a: JunctionBox, b: JunctionBox): Double {
    val key = setOf(a, b)
    /*if (cache.containsKey(key)) {
        return cache.getValue(key)
    }*/
    val value = sqrt(
        (a.x - b.x).toDouble().pow(2.0) +
                (a.y - b.y).toDouble().pow(2.0) +
                (a.z - b.z).toDouble().pow(2.0)
    )
    /*cache[key] = value*/
    return value
}
