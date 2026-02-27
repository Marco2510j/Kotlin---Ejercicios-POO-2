class Descuento {
    var monto: Double = 0.0
    fun calcularDescuento(): Double {
        return if (monto < 1000) {
            0.0
        } else if (monto in 1000.0..2999.99) {
            monto * 0.10
        } else {
            monto * 0.20
        }
    }
    fun totalAPagar(): Double {
        return monto - calcularDescuento()
    }
}
fun main() {
    val compra = Descuento()
    compra.monto = 3200.0
    println(compra.calcularDescuento()) // 640.0
    println(compra.totalAPagar())       // 2560.0
}