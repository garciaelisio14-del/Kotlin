fun substrair(x: Int, y: Int): Int{
    return x - y
}

fun multiplicar(x: Int, y: Int) : Double {
    return (x * y).toDouble()
}

fun dividir(x: Int, y: Int) : Float {
    return (x / y).toFloat()
}

fun main(){
    val result = 1
    when(result){
        1 -> println(substrair(4, 2))
        2 -> println(multiplicar(4, 2))
        3 -> println(dividir(4, 0))
    }
}