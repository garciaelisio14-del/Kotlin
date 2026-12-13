package Colecoes.Lists

fun main(){
    val nomes = listOf(" Elisio", " Princesa" , " Maura")
        println(" Os nomes são ${nomes}.")
    val shapes : MutableList <String> = mutableListOf(" Elisio", " Princesa" , " Maura")
           // shapes[0] = " Garcia "
    println(" Os nomes são ${shapes}.")

    val shap : List<String> = shapes
    println(shap)
    print(shap[2])
}

