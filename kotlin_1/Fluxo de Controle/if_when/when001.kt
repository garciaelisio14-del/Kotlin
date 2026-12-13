package `Fluxo de Controle`.if_when

fun main(){

    val traffic = "Red"

    // when sem sujeito
    val trafico = when{
        traffic == " Green " -> "go"
        traffic == " Yellow " -> "slow down"
        traffic == "Red" -> "stop"
        else -> " Bad Function"
    }

    print(trafico)
}