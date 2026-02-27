class ValidadorEdad {
    var edad: Int = 0
    fun categoria(): String {
        return if (edad < 18) {
            "Menor de edad"
        } else if (edad in 18..64) {
            "Adulto"
        } else {
            "Adulto mayor"
        }
    }
}
fun main() {
    val persona = ValidadorEdad()
    persona.edad = 70
    println(persona.categoria()) // Adulto mayor
}