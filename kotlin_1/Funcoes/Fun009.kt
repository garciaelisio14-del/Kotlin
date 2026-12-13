fun passarFuncao(){
    val number = listOf(1, -2,3,0,5,-6)
    val isPositivo = number.filter { x -> x > 0 }
    val isNegativo = number.filter({ x -> x < 0 })

    println(" Números negativos $isNegativo .")
    println(" Números negativos $isPositivo .")
}

fun main(){
    passarFuncao()
}