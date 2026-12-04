package oop_156039_MilatulArham.week12

fun main() {
    println(" === TEST RUNCATCHING === ")
    val result: Result<Int> = runCatching {
        "42X".toInt()
    }
}