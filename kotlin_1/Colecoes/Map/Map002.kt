package Colecoes.Map

fun main(){
    val juiceMena : MutableMap<String, Int> = mutableMapOf("Banana" to 234, "Pessego" to 424, "Pera" to 342)
        println(juiceMena)
    juiceMena.remove("Pessego")
        println(" Elemento removido ${juiceMena}")
        println(" Contagem dos elementos do mapa ${juiceMena.count()}")
        println(" Elementos que pertence no mapa ${juiceMena.containsKey("Kiwi")}")


}