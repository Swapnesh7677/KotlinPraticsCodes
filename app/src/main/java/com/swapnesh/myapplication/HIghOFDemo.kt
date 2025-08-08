package com.swapnesh.myapplication

fun main(){

    val sum = calculate(3,5){
        a,b->a+b
    }
    println(sum)

    val mul = calculate(5,6){
        a,b -> a*b
    }
    println(mul)



    val sumresult = calculate(10,20 ,::sum)
    println(sumresult)

}

 fun calculate(a:Int, b:Int,op:(Int,Int)->Int):Int{
    return  op(a,b)
}
 fun sum(x:Int,Y:Int) = x+Y