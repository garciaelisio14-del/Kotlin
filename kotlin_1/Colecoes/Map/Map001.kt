package Colecoes.Map

fun main(){
    val idade = mapOf(" Elisio " to 22, " Maura " to 24, " Princesa " to 19)
        println("As chaves-valores do mapa : ${idade}")
    val juiceMena : MutableMap<String, Int> = mutableMapOf("Banana" to 234, "Pessego" to 424, "Pera" to 342)
        println(juiceMena)
    val juice : Map<String, Int> = juiceMena
        println(juice)
        juiceMena["Banana"] = 2000
        print(juiceMena["Banana"])
}