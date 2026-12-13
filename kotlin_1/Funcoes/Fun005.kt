fun media(x:Int , y:Int) = (x+y)/2
fun letra(texto:String) : String {
    return texto.uppercase()
}

fun main(){
    println(media(4, 2))
    print(letra("Elisio"))
}