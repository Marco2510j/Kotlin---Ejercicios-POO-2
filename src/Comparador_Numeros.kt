class Comparador {
    var numero1: Int = 0
    var numero2: Int = 0
    fun comparar(): String {
        return if (numero1 > numero2) {
            "El número 1 es mayor"
        } else if (numero2 > numero1) {
            "El número 2 es mayor"
        } else {
            "Son iguales"
        }
    }
}
fun main() {
    val comp = Comparador()
    comp.numero1 = 10
    comp.numero2 = 10
    println(comp.comparar()) // Son iguales
}