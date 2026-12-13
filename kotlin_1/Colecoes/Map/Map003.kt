package Colecoes.Map

fun main(){
    val juiceMena : MutableMap<String, Int> = mutableMapOf("Banana" to 234, "Pessego" to 424, "Pera" to 342)
        println(juiceMena.keys)
        println(juiceMena.values)
        println( "Pera" in juiceMena)
        println( "Pera" in juiceMena.keys)
        println( 234 in juiceMena.values)

}