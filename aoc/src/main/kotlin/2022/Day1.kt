package `2022`

import java.nio.file.Files
import kotlin.io.path.Path

fun main() {
    val caloriePacks = mutableListOf<List<Long>>()
    var currentPack = mutableListOf<Long>()
    Files.readAllLines(Path("input.txt")).forEach {
        if(it.isBlank()){
            caloriePacks.add(currentPack)
            currentPack = mutableListOf()
        }else {
            currentPack+= it.toLong()
        }
    }
    caloriePacks.map { it.sumOf { long -> long } }
        .sortedDescending()
        .take(3)
        .sum()
        .let { println(it) }
}
