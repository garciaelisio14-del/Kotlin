fun imprimirMensagem( message: String, prefix: String){
    print(" [$prefix] $message")
}

fun main(){
    //imprimirMensagem(prefix ="log", message = "Hello")
    imprimirMensagem("log","Hello")
    imprimirMensagem("Hello", "log")

}