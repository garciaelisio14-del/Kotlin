fun lengthStr(maybe : String?):Int?=maybe?.length

fun main(){
    val nullString : String? = " null "
    println(lengthStr(nullString))
}