class Class002 (val id : Int, var email : String){
    //val category : String = ""
    fun imprimir(){
        println("Id : $id - Email : $email")
    }
}

fun main(){
    val contacto = Class002(1, "garciaelisio14")
    contacto.imprimir()
}