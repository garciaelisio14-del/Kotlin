package Colecoes.Lists

fun main(){
    val shapes : MutableList <String> = mutableListOf(" Elisio", " Princesa" , " Maura")
         println(" Os nomes são ${shapes}.")

    //shapes.add("Esperança")
       // println(" Os nomes são ${shapes}.")
    shapes.remove("Esperanca")
        println(" Os nomes são ${shapes}.")

}