package `Fluxo de Controle`.if_when

fun main(){
    val num1 : Int = 10
    val num2 : Int = 450
    val num3 : Int = 100

    if(num1 > num2 || num1 > num3){
        print(" O maior número é ${num1}")
    } else if(num2 > num3){
        print(" O maior número é ${num2}")
    }else {
        print(" O maior número é ${num3}")
    }

}