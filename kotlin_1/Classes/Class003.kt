// Classes de dados

data class Class003 (val id : Int, var email : String) {
    fun imprimir(){
        println("Id : $id - Email : $email")
    }
}

fun main(){
    val contacto = Class003(1, "garciaelisio14")
    contacto.imprimir()
}