package Colecoes.Set

import com.sun.jdi.IntegerValue

fun main(){
    val shap = setOf("Elisio", " Augusto ", " Garcia ", " Princesa ", " Elisio ")
        println("Os nomes contidos são ${shap}")
    val num : MutableSet<Int> = mutableSetOf(1,2,23,6,8,1,3,4,2)
        println(" Os numeros são ${num}")

    val shapes : Set<Int> = num
        println(shapes)
}