// Segurança Nula

fun main(){
    var neverNull : String = "this"
        neverNull = "null"
    var nullable : String ? = " ok "
        nullable = null

    fun strLength(notNull: String) : Int{
        return notNull.length
        println(strLength(neverNull))
    }
}