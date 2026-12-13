package `Fluxo de Controle`.if_when

fun main(){
   //val num1 = 19
   // val num2 = 199
      //  print( if (num1 > num1) num1 else num2 )

    val sau = " Olá, mundo"

    // o when pode ser usado como instrução ou como expressão uma instrução não retorna nada, mas executa lições.

    // instrucaa
    //when(sau){
      //  "1" -> println("One special")
      //  "5" -> println(" Normal")
      //  " Olá, mundo" -> println(" Yes! ")
      //  else -> println(" Nothing")
    // }

    //expressao
    val result = when(sau){

        "1" -> "One special"
        "5" -> " Normal"
        " Olá, mundo" -> " Yes! "
        else -> " Nothing"
        }
    print(result)

}