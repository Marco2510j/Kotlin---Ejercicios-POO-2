class Evaluador {

    var calificacion: Int = 0

    fun resultado(): String {
        return if (calificacion < 6) {
            "Reprobado"
        } else if (calificacion in 6..7) {
            "Suficiente"
        } else if (calificacion in 8..9) {
            "Bueno"
        } else if (calificacion == 10) {
            "Excelente"
        } else {
            "Calificación inválida"
        }
    }
}
fun main() {
    val eval = Evaluador()
    eval.calificacion = 8
    println(eval.resultado()) // Bueno
}