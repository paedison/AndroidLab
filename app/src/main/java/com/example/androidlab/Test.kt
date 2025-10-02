package com.example.androidlab

var data1: String = "01"

fun main() {
    data1 = """
        Hello
        World
    """.trimIndent()
    println(data1)
    print("data: ${data1}")
}
