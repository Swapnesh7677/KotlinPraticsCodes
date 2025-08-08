package com.swapnesh.myapplication

fun main(){

    val newstr = "aaabbfrwss"
    println(occurrence(newstr))

    println(countCharacterOccurrences(newstr))


    println(charOccurrence("abbcddefffghhijkklmmm"))
}

fun occurrence(str:String):String{
    val  strcom = StringBuilder()
    var count = 1

    for(i in 1 until str.length){
        if (str[i]==str[i-1]){
            count++
        }else{
            strcom.append(str[i-1]).append(count)
            count=1
        }

    }
    strcom.append(str.last()).append(count)
    return  strcom.toString()
}


fun countCharacterOccurrences(input: String): Map<Char, Int> {
    return input.groupingBy { it }.eachCount()
}


fun charOccurrence(str:String):String{
    var strOcc = StringBuilder()
    var count= 1

    for(i in 1 until str.length){

        if(str[i] == str[i-1]){
            count ++
        }
        else{
            strOcc.append(str[i]).append(count)
            count =1
        }
    }
    strOcc.append(str.last()).append(count)

    return strOcc.toString()
}

