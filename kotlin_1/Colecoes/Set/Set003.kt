package Colecoes.Set

fun main(){
    val num : MutableSet<Int> = mutableSetOf(1,2,23,6,8,1,3,4,2)
        println(" Os numeros são ${num}")

    num.add(100)
        println(" Número adicionado ${num}")
    num.remove(23)
        println(" Número removido  ${num}")


}