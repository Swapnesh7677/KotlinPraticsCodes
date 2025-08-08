package com.swapnesh.myapplication

fun main(){

    val input = listOf(10, 20, 30, 40, 50, 60)
    val output = input.takeLast(2) + input.dropLast(2)
     println(output)


    val output1 = mutableListOf<Int>()

    output1.add(input[4])
    output1.add(input[5])

    for(i in 0..3){
        output1.add(input[i])
    }

    println(output1)

}

//takelast() --Returns a list containing the last n elements of the original list

//droplast()-- Returns a list with the last n elements removed.