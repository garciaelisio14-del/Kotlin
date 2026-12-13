class Class001 (val id : Int, var email : String){
    val category : String = ""
}

fun main(){
    val contacto = Class001(1, "garciaelisio14")
    //print("Id : $contacto.id - Email : $contacto.email")
    print("Email : ${contacto.email}")
}