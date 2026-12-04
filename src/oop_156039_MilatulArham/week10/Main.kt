package oop_156039_MilatulArham.week10

fun main() {
    println(" === TEST GENERIC CLASS === ")
    val intBox = Box(100)
    val stringBox = Box("Generics in Kotlin")

    println("Isi intBox: ${intBox.value}")
    printn("Isi stringBox: ${stringBox.value}")
}