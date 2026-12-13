import kotlin.math.*

fun f(t: Double) = sqrt(abs(t)) + 5 * t.pow(3)

fun main() {
    val a = DoubleArray(11) { readLine()?.toDouble() ?: 0.0 }
    a.withIndex().reversed().forEach { (i, t) ->
        val y = f(t)
        println(if (y > 400) "$i TOO LARGE" else "$i $y")
    }
}