import java.math.BigInteger
import java.nio.file.Files
import kotlin.collections.forEachIndexed
import kotlin.io.path.Path

fun main() {
    Files.readAllLines(Path("input.txt")).fold(BigInteger.ZERO) { acc, line ->
        var bank = line.map { it.digitToInt() }.toMutableList()

        val voltage = processBank(bank)

        println(voltage)
        acc.add(BigInteger.valueOf(voltage))
    }.let { println(it) }
}

fun processBank(bank: MutableList<Int>): Long {
    var largestNumber = 0L

    bank.forEachIndexed { outerIndex, outerDigit ->
        var finalNumberString = "$outerDigit"
        var remainingBank = bank.drop(outerIndex + 1)
        if(bank.size - (outerIndex+1) < 11) return@forEachIndexed
        (11 downTo 1).forEach { numbersLeftToProcess ->
            //get highest number in remaining bank that leaves enough indexes for the remaining
            var highestNumber = 0
            var highestIndex = 0
            remainingBank.forEachIndexed { index, digit ->
                if (digit > highestNumber && remainingBank.size - index >= numbersLeftToProcess) {
                    highestNumber = digit
                    highestIndex = index
                }
            }
            finalNumberString += highestNumber
            remainingBank = remainingBank.drop(highestIndex+1)
        }
        if(largestNumber< finalNumberString.toLong()) largestNumber = finalNumberString.toLong()
    }

    return largestNumber
}
