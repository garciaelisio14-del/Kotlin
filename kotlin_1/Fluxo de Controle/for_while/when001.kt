package `Fluxo de Controle`.for_while

fun main(){
    var i = 1
    var fat = 1
    val num = 5

    while ( i <= num){
        fat *= i
        i++
    }
    print(" O valor do factorial do número $num é $fat.")
}