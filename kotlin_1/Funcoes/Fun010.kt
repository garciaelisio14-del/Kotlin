fun toSeconds(time: String):(Int) -> Int = when(time){
    "hour" -> {value -> value * 3600}
    "minute" -> {value -> value * 60}
    "second" -> {value -> value}
    else -> {value -> value}

}

fun main(){
    val timeM = listOf(1,2,3,15)
    val min2Sec = toSeconds("minute")
    val totalTime = timeM.map(min2Sec).sum()
    println(totalTime)
}